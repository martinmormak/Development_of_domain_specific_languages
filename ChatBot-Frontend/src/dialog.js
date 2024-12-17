const appDiv = document.getElementById('app');
const chatWindow = document.createElement("div");
import { Client as PahoClient, Message as PahoMessage } from 'paho-mqtt';

export function startDialog() {
    appDiv.innerHTML = '';

    appDiv.appendChild(chatWindow);
    chatWindow.className = 'chatWindow';

    // addUserChatBubble("user", "hello");
    // addUserChatBubble("chatbot", "Lorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has been the industry's standard dummy text ever since the 1500s, when an unknown printer took a galley of type and scrambled it to make a type specimen book. It has survived not only five centuries, but also the leap into electronic typesetting, remaining essentially unchanged. It was popularised in the 1960s with the release of Letraset sheets containing Lorem Ipsum passages, and more recently with desktop publishing software like Aldus PageMaker including versions of Lorem Ipsum.");
    // addUserChatBubble("user", "ok");

    // Create client and connect it to OpenLab student broker
    const clientId = `zm777gy`;
    const host = "openlab.kpi.fei.tuke.sk";
    const port = 80;

    // Create Paho MQTT Client
    const client = new PahoClient(host, port, clientId);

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
        }
    };

// Connect to the broker
    client.connect({
        onSuccess: () => {
            console.log(`${new Date().toISOString()} - Connected to MQTT broker.`);

            // Subscribe to a topic
            const topic = 'experiments/voice/recognition/zm777gy';
            client.subscribe(topic);
            console.log(`${new Date().toISOString()} - Subscribed to topic: ${topic}`);

            // Publish a message after 2 seconds
            setTimeout(() => {
                const payload = 'Hello from Paho MQTT (npm)!';
                const message = new PahoMessage(payload);
                message.destinationName = 'example/test-client/nodejs/messages';
                client.send(message);
                console.log(`${new Date().toISOString()} - Message sent: "${payload}"`);

                // Optional: Disconnect client
                // client.disconnect();
                // console.log(`${new Date().toISOString()} - Client disconnected.`);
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




}