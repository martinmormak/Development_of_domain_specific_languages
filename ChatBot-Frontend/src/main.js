import './style.css'
import {startDialog} from "./dialog.js";
import mqtt from "mqtt";
import {Buffer} from "buffer";
import { Client as PahoClient, Message as PahoMessage } from 'paho-mqtt';

init();

function init() {
    const newDialogBtn = document.getElementById('new-dialog-btn');
    newDialogBtn.addEventListener('click', () => {
        startDialog();
    })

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