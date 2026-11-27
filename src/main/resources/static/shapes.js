function drawShape(ctx, shape) {
    ctx.fillStyle = shape.color;
    ctx.strokeStyle = shape.color;
    ctx.lineWidth = 2;
    ctx.beginPath();

    if (shape.type === 'circle') {
        ctx.arc(shape.x, shape.y, shape.size, 0, Math.PI * 2);
    } else if (shape.type === 'square') {
        let mitad = shape.size / 2;
        ctx.rect(shape.x - mitad, shape.y - mitad, shape.size, shape.size);
    } else if (shape.type === 'triangle') {
        ctx.moveTo(shape.x, shape.y - shape.size);
        ctx.lineTo(shape.x - shape.size, shape.y + shape.size);
        ctx.lineTo(shape.x + shape.size, shape.y + shape.size);
        ctx.closePath();
    } else if (shape.type === 'star') {
        let paso = (Math.PI * 2) / 14;
        for (let i = 0; i < 14; i++) {
            let radio = shape.size;
            if (i % 2 !== 0) radio = shape.size / 2.5;
            
            let px = shape.x + Math.cos(i * paso) * radio;
            let py = shape.y + Math.sin(i * paso) * radio;
            
            if (i === 0) ctx.moveTo(px, py);
            else ctx.lineTo(px, py);
        }
        ctx.closePath();
    } else if (shape.type === 'freedraw') {
        ctx.lineWidth = shape.size / 2;
        ctx.lineCap = 'round';
        ctx.lineJoin = 'round';
        ctx.moveTo(shape.points[0].x, shape.points[0].y);
        for (let i = 1; i < shape.points.length; i++) {
            ctx.lineTo(shape.points[i].x, shape.points[i].y);
        }
        ctx.stroke();
        return;
    }

    if (shape.fill) ctx.fill();
    else ctx.stroke();
}