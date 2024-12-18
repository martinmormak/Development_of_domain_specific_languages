import './style.css'
import {startDialog} from "./dialog.js";
import mqtt from "mqtt";
import {Buffer} from "buffer";
import { Client as PahoClient, Message as PahoMessage } from 'paho-mqtt';

const appDiv = document.getElementById('app');

init();

export function init() {
    appDiv.innerHTML = `
      <header>
        <h1>Dialog ChatBot</h1>
      </header>
      <main>
        <p>Welcome! You can start a dialog here...</p>
        <button class="btn" id="new-dialog-btn">New dialog</button>
      </main>`

    const newDialogBtn = document.getElementById('new-dialog-btn');
    newDialogBtn.addEventListener('click', () => {
        startDialog();
    })
}