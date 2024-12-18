import { Client as PahoClient, Message as PahoMessage } from 'paho-mqtt';

import { init } from './main.js'

const appDiv = document.getElementById('app');
const chatWindow = document.createElement("div");

export function startDialog() {
    appDiv.innerHTML = '';

    appDiv.appendChild(chatWindow);
    chatWindow.className = 'chatWindow';

    // Create client and connect it to OpenLab student broker
    const clientId = `vr651eh`;
    const host = "openlab.kpi.fei.tuke.sk";
    const port = 80;

    // Create Paho MQTT Client
    const client = new PahoClient(host, port, clientId);

    fetch("http://localhost:8080/welcomeMessage")
        .then(response => {
            return response.text();
        })
        .then(data => {
            addUserChatBubble("chatbot", data);
        })
        .catch(error => {
            console.log(error);
        })

// Event: Connection lost
    client.onConnectionLost = (responseObject) => {
        console.error(`${new Date().toISOString()} - Connection lost:`, responseObject.errorMessage);
    };

// Event: Message received
    client.onMessageArrived = (message) => {
        console.log(`${new Date().toISOString()} - Message received on topic "${message.destinationName}": ${message.payloadString}`);
        const spokenMessage = JSON.parse(message.payloadString);

        if (spokenMessage.status === "recognized" && spokenMessage.recognized !== "") {
            addUserChatBubble("user", spokenMessage.recognized);

            console.log("message " + spokenMessage.recognized);

            fetch("http://localhost:8080/prompt", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                },
                body: JSON.stringify({
                    input:  spokenMessage.recognized
                })
            })
            .then(response => {
                return response.json();
            })
            .then(data => {
                const payload = JSON.stringify({say: data.response, lang: 'en-US'});
                const message = new PahoMessage(payload);
                message.destinationName = 'openlab/audio';
                client.send(message)

                addUserChatBubble("chatbot", data.response);
                if (data.quit === 'true') {
                    client.disconnect();
                    setTimeout(() => init(), 3000);
                }
            })
            .catch(error => {
                console.log(error);
            })
        }
    };

// Connect to the broker
    client.connect({
        onSuccess: () => {
            console.log(`${new Date().toISOString()} - Connected to MQTT broker.`);

            // Subscribe to a topic
                const topic = 'openlab/voice/recognition';
                client.subscribe(topic);
                console.log(`${new Date().toISOString()} - Subscribed to topic: ${topic}`);

            // Publish a message after 2 seconds
            setTimeout(() => {
                const payload = JSON.stringify({process: 'chromespeech', action: '<start>'});
                const message = new PahoMessage(payload);
                message.destinationName = 'openlab/process-manager/3x3';
                client.send(message);
                // console.log(`${new Date().toISOString()} - Message sent: "${payload}"`);
            }, 2000);
        },
        onFailure: (error) => {
            console.error(`${new Date().toISOString()} - Connection failed:`, error.errorMessage);
        },
        keepAliveInterval: 10,  // Keepalive interval in seconds
        cleanSession: false,    // Persistent session
    });



}

function addUserChatBubble(sender, message) {
    const messageContainer = document.createElement("div");

    if (sender === "chatbot") {
        messageContainer.className = "message-container chatbot-container";
    } else {
        messageContainer.className = "message-container user-container";
    }

    const userIcon = document.createElement("img");
    userIcon.className = "user-icon";
    userIcon.src = sender === "chatbot" ? "../images/bot_img.png" : "../images/user_img.png";


    const bubble = document.createElement("div");
    bubble.className = `bubble ${sender}`;
    bubble.textContent = message;

    if (sender === "chatbot") {
        messageContainer.appendChild(userIcon);
        messageContainer.appendChild(bubble);
    } else {
        messageContainer.appendChild(bubble);
        messageContainer.appendChild(userIcon);
    }

    chatWindow.appendChild(messageContainer);

    appDiv.scrollTop = appDiv.scrollHeight - appDiv.clientHeight;

    appDiv.scrollTo({
        top: appDiv.scrollHeight,
        behavior: 'smooth'
    });
}