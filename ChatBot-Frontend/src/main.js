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



}