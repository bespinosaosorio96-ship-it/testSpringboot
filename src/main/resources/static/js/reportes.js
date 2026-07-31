document.addEventListener('DOMContentLoaded', () => {
    const movimientosForm = document.getElementById('movimientos-form');
    const auditoriasForm = document.getElementById('auditorias-form');
    const movimientosReporteTable = document.getElementById('movimientos-reporte-table').getElementsByTagName('tbody')[0];
    const auditoriasReporteTable = document.getElementById('auditorias-reporte-table').getElementsByTagName('tbody')[0];

    movimientosForm.addEventListener('submit', async (e) => {
        e.preventDefault();
        const formData = new FormData(movimientosForm);
        const params = new URLSearchParams();
        for (let pair of formData.entries()) {
            if (pair[1]) {
                params.append(pair[0], pair[1]);
            }
        }
        try {
            const response = await fetch(`/api/reportes/movimientos?${params.toString()}`);
            if (!response.ok) {
                throw new Error('Error al generar el reporte de movimientos');
            }
            const data = await response.json();
            renderMovimientosReporte(data);
        } catch (error) {
            console.error(error);
            alert(error.message);
        }
    });

    auditoriasForm.addEventListener('submit', async (e) => {
        e.preventDefault();
        const formData = new FormData(auditoriasForm);
        const params = new URLSearchParams();
        for (let pair of formData.entries()) {
            if (pair[1]) {
                params.append(pair[0], pair[1]);
            }
        }
        try {
            const response = await fetch(`/api/reportes/auditorias?${params.toString()}`);
            if (!response.ok) {
                throw new Error('Error al generar el reporte de auditoría');
            }
            const data = await response.json();
            renderAuditoriasReporte(data);
        } catch (error) {
            console.error(error);
            alert(error.message);
        }
    });

    function renderMovimientosReporte(data) {
        movimientosReporteTable.innerHTML = '';
        data.forEach(row => {
            const tr = document.createElement('tr');
            tr.innerHTML = `
                <td>${row.id}</td>
                <td>${new Date(row.fecha).toLocaleString()}</td>
                <td>${row.tipoMovimiento}</td>
                <td>${row.usuarioResponsable}</td>
                <td>${row.bodegaOrigen || ''}</td>
                <td>${row.bodegaDestino || ''}</td>
                <td>${row.producto}</td>
                <td>${row.cantidad}</td>
            `;
            movimientosReporteTable.appendChild(tr);
        });
    }

    function renderAuditoriasReporte(data) {
        auditoriasReporteTable.innerHTML = '';
        data.forEach(row => {
            const tr = document.createElement('tr');
            tr.innerHTML = `
                <td>${row.id}</td>
                <td>${row.tipoOperacion}</td>
                <td>${new Date(row.fechaHora).toLocaleString()}</td>
                <td>${row.usuario}</td>
                <td>${row.entidadAfectada}</td>
                <td>${row.entidadId}</td>
                <td>${row.campoModificado}</td>
                <td>${row.valoresAnteriores}</td>
                <td>${row.valoresNuevos}</td>
            `;
            auditoriasReporteTable.appendChild(tr);
        });
    }
});
