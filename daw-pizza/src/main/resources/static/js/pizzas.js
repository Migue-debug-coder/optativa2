/**
 * =========================================================================
 * ÚNICO ARCHIVO JS A MODIFICAR
 * Configura: endpoint, columnas de la tabla y mapeo de tus inputs.
 * =========================================================================
 */

document.addEventListener('DOMContentLoaded', () => {
   const manager =  new CrudManager({
        // 1. Ruta base de tu controlador Spring Boot (ej: '/api/pizzas', '/api/pedidos')
        endpoint: '/pizzas',

        // 2. Propiedades exactas del JSON que quieres mostrar en la tabla
        columnas: ['id', 'nombre', 'precio', 'vegetariana', 'vegana', 'bordes', 'disponible'],

        // (Opcional) Si el formulario tiene un <select> que viene de la API, cárgalo aquí:
        // alAbrirForm: () => cargarSelect('campoSelect', '/api/otra-entidad', x => x.nombre),

        // 3. Capturar los valores de tus <input> del HTML para enviarlos (POST / PUT)
        leerFormulario: () => ({
            nombre: document.getElementById('pizza-nombre').value,
            descripcion: document.getElementById('pizza-descripcion').value,
            precio: parseFloat(document.getElementById('pizza-precio').value) || null,
			vegetariana: document.getElementById('pizza-vegetariana').checked,
			vegana: document.getElementById('pizza-vegana').checked,
			bordes: document.getElementById('pizza-bordes').checked,
			disponible: document.getElementById('pizza-disponible').checked
        }),

        // 4. Cargar los valores del JSON en tus <input> al pulsar "Editar"
        rellenarFormulario: (pizza) => {
            document.getElementById('pizza-nombre').value = pizza.nombre ?? '';
            document.getElementById('pizza-descripcion').value = pizza.descripcion ?? '';
            document.getElementById('pizza-precio').value = pizza.precio ?? '';
			document.getElementById('pizza-vegetariana').checked = Boolean(pizza.vegetariana);
			document.getElementById('pizza-vegana').checked = Boolean(pizza.vegana);
			document.getElementById('pizza-bordes').checked = Boolean(pizza.bordes);
			document.getElementById('pizza-disponible').checked = Boolean(pizza.disponible);
        },
		
		limpiarFormulario: () => {
		    document.getElementById('pizza-disponible').checked = true;
		},
		

        // =====================================================================
        // 5. (OPCIONAL) ENTIDAD DÉBIL / MAESTRO-DETALLE (ej. Pedido -> PizzaPedido)
        // Descomenta este bloque SOLO si esta entidad tiene ítems dependientes.
        // =====================================================================
        /*
        subCrud: {
            titulo: 'Líneas del Registro',
            botonTexto: 'Ítems',
            subRuta: 'hijos', // Construye: /api/recurso/{id}/hijos
            columnas: ['id', 'nombreHijo', 'cantidad', 'precio'],
            alAbrir: () => cargarSelect('subSelect', '/api/catalogo', x => `${x.nombre} (${x.precio}€)`),
            leerFormulario: () => ({
                relacionId: parseInt(document.getElementById('subSelect').value, 10) || null,
                cantidad: parseFloat(document.getElementById('subCantidad').value) || null
            }),
            rellenarFormulario: (hijo) => {
                document.getElementById('subSelect').value = hijo.relacionId ?? '';
                document.getElementById('subCantidad').value = hijo.cantidad ?? '';
            }
        }
        */
    });
	
	document.getElementById('btn-con-ingrediente')
	    .addEventListener('click', () => {
	        const ingrediente =
	            document.getElementById('filtro-ingrediente').value.trim();

	        if (ingrediente) {
	            manager.cargarTodos(
	                `/pizzas/ingrediente?ingrediente=${encodeURIComponent(ingrediente)}`
	            );
	        }
	});

	document.getElementById('btn-sin-ingrediente')
	    .addEventListener('click', () => {
	        const ingrediente =
	            document.getElementById('filtro-ingrediente').value.trim();

	        if (ingrediente) {
	            manager.cargarTodos(
	                `/pizzas/sin-ingrediente?ingrediente=${encodeURIComponent(ingrediente)}`
	            );
	        }
	});

	document.getElementById('btn-disponibles')
	    .addEventListener('click', () => {
	        manager.cargarTodos('/pizzas/disponibles');
	});
});