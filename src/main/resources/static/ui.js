function renderObjectsList(shapes, isReadOnly, onDeleteCallback) {
    let objectsList = document.getElementById('objects-list');
    objectsList.innerHTML = '';

    for (let i = 0; i < shapes.length; i++) {
        let li = document.createElement('li');
        li.textContent = shapes[i].name + ' ';

        if (!isReadOnly) {
            let btn = document.createElement('button');
            btn.type = 'button';
            btn.textContent = 'Eliminar';
            btn.className = 'btn btn-primary';
            btn.onclick = function () {
                onDeleteCallback(i);
            };
            li.appendChild(btn);
        }

        objectsList.appendChild(li);
    }
}
