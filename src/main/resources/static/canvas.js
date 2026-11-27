let canvas = document.getElementById('canvas');
let ctx = canvas.getContext('2d');
let toolSelect = document.getElementById('tool-select');
let sizeRange = document.getElementById('size-range');
let fillCheckbox = document.getElementById('fill-checkbox');
let colorPicker = document.getElementById('color-picker');
let canvasWidthInput = document.getElementById('canvas-width');
let canvasHeightInput = document.getElementById('canvas-height');
let undoBtn = document.getElementById('undo-btn');
let redoBtn = document.getElementById('redo-btn');

// --- R03: Guardar y restaurar configuración del editor ---
function saveEditorConfig() {
    if (!toolSelect) return;
    localStorage.setItem('editor_config', JSON.stringify({
        tool: toolSelect.value,
        size: sizeRange.value,
        fill: fillCheckbox.checked,
        color: colorPicker.value,
        width: canvasWidthInput ? canvasWidthInput.value : canvas.width,
        height: canvasHeightInput ? canvasHeightInput.value : canvas.height
    }));
}

function loadEditorConfig() {
    let savedConfig = localStorage.getItem('editor_config');
    if (!savedConfig || !toolSelect) return;

    let config = JSON.parse(savedConfig);
    if (config.tool !== undefined) toolSelect.value = config.tool;
    if (config.size !== undefined) sizeRange.value = config.size;
    if (config.fill !== undefined) fillCheckbox.checked = config.fill;
    if (config.color !== undefined) colorPicker.value = config.color;

    // Si es un dibujo nuevo (sin datos guardados), restaurar también ancho y alto
    if (!canvas.getAttribute('data-shapes') && canvasWidthInput && canvasHeightInput) {
        if (config.width) {
            canvasWidthInput.value = config.width;
            canvas.width = parseInt(config.width);
        }
        if (config.height) {
            canvasHeightInput.value = config.height;
            canvas.height = parseInt(config.height);
        }
    }
}

window.addEventListener('DOMContentLoaded', loadEditorConfig);
loadEditorConfig();

if (toolSelect) {
    toolSelect.addEventListener('change', saveEditorConfig);
    sizeRange.addEventListener('input', saveEditorConfig);
    sizeRange.addEventListener('change', saveEditorConfig);
    fillCheckbox.addEventListener('change', saveEditorConfig);
    colorPicker.addEventListener('input', saveEditorConfig);
    colorPicker.addEventListener('change', saveEditorConfig);
}

let shapes = [];
let isDrawing = false;
let counter = 1;

let undoStack = [];
let redoStack = [];

function addHistoryLog(text) {
    let historyList = document.getElementById('history-list');
    if (!historyList) return;
    let li = document.createElement('li');
    li.textContent = text;
    historyList.appendChild(li);
}

function updateUndoRedoButtons() {
    if (undoBtn) undoBtn.disabled = undoStack.length === 0;
    if (redoBtn) redoBtn.disabled = redoStack.length === 0;
}

function saveStateForUndo(actionDescription) {
    undoStack.push(JSON.stringify(shapes));
    redoStack = [];
    addHistoryLog(actionDescription);
    updateUndoRedoButtons();
}

if (undoBtn) {
    undoBtn.addEventListener('click', function () {
        if (undoStack.length === 0) return;
        redoStack.push(JSON.stringify(shapes));
        shapes = JSON.parse(undoStack.pop());
        addHistoryLog('Deshacer');
        updateUndoRedoButtons();
        redrawAll();
    });
}

if (redoBtn) {
    redoBtn.addEventListener('click', function () {
        if (redoStack.length === 0) return;
        undoStack.push(JSON.stringify(shapes));
        shapes = JSON.parse(redoStack.pop());
        addHistoryLog('Rehacer');
        updateUndoRedoButtons();
        redrawAll();
    });
}

let initialData = canvas.getAttribute('data-shapes');
if (initialData) {
    let parsed = JSON.parse(initialData);
    if (Array.isArray(parsed)) {
        shapes = parsed;
    } else {
        shapes = parsed.shapes || [];
        if (parsed.width) canvas.width = parsed.width;
        if (parsed.height) canvas.height = parsed.height;
    }
    if (canvasWidthInput) canvasWidthInput.value = canvas.width;
    if (canvasHeightInput) canvasHeightInput.value = canvas.height;
    counter = shapes.length + 1;
    redrawAll();
}

function updateCanvasSize() {
    let w = parseInt(canvasWidthInput.value);
    let h = parseInt(canvasHeightInput.value);
    if (w >= 100 && w <= 2000) canvas.width = w;
    if (h >= 100 && h <= 2000) canvas.height = h;
    saveEditorConfig();
    saveStateForUndo('Cambio de tamaño del canvas a ' + canvas.width + 'x' + canvas.height);
    redrawAll();
}

if (canvasWidthInput && canvasHeightInput) {
    canvasWidthInput.addEventListener('change', updateCanvasSize);
    canvasHeightInput.addEventListener('change', updateCanvasSize);
}

function redrawAll() {
    ctx.clearRect(0, 0, canvas.width, canvas.height);
    for (let i = 0; i < shapes.length; i++) {
        drawShape(ctx, shapes[i]);
    }
    renderObjectsList(shapes, toolSelect === null, function (index) {
        let removedName = shapes[index].name;
        saveStateForUndo('Eliminado: ' + removedName);
        shapes.splice(index, 1);
        redrawAll();
    });
}

function getMousePos(e) {
    let rect = canvas.getBoundingClientRect();
    return {
        x: Math.round(e.clientX - rect.left),
        y: Math.round(e.clientY - rect.top)
    };
}

canvas.addEventListener('mousedown', function (e) {
    if (!toolSelect || !toolSelect.value) return;

    let pos = getMousePos(e);
    let tool = toolSelect.value;
    let color = colorPicker.value;
    let shapeName = tool + ' ' + counter++ + ' (' + color + ')';

    saveStateForUndo('Añadido: ' + shapeName);

    let shape = {
        type: tool,
        name: shapeName,
        size: parseInt(sizeRange.value),
        color: color
    };

    if (tool === 'freedraw') {
        isDrawing = true;
        shape.points = [pos];
    } else {
        shape.x = pos.x;
        shape.y = pos.y;
        shape.fill = fillCheckbox.checked;
    }

    shapes.push(shape);
    redrawAll();
});

canvas.addEventListener('mousemove', function (e) {
    if (!isDrawing) return;
    shapes[shapes.length - 1].points.push(getMousePos(e));
    redrawAll();
});

canvas.addEventListener('mouseup', function () {
    isDrawing = false;
});

let clearAllBtn = document.getElementById('clear-all-btn');
if (clearAllBtn) {
    clearAllBtn.addEventListener('click', function () {
        if (shapes.length === 0) return;
        saveStateForUndo('Borrados todos los objetos');
        shapes = [];
        redrawAll();
    });
}

let drawingForm = document.getElementById('drawing-form');
if (drawingForm) {
    drawingForm.addEventListener('submit', function () {
        let payload = {
            width: canvas.width,
            height: canvas.height,
            shapes: shapes
        };
        document.getElementById('shapes-json-input').value = JSON.stringify(payload);
    });
}