import './style.css'
import {startDialog} from "./dialog.js";

init();

function init() {
    const newDialogBtn = document.getElementById('new-dialog-btn');
    newDialogBtn.addEventListener('click', () => {
        startDialog();
    })
}