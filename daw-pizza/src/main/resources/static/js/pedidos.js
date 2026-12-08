/**
 * =========================================================================
 * ÚNICO ARCHIVO JS A MODIFICAR
 * Configura: endpoint, columnas de la tabla y mapeo de tus inputs.
 * =========================================================================
 */

document.addEventListener('DOMContentLoaded', () => {
    const manager = new CrudManager({
        // 1. Ruta base de tu controlador Spring Boot (ej: '/api/pizzas', '/api/pedidos')
		endpoint: '/pedidos',
		
		// 2. Propiedades exactas del JSON que quieres mostrar en la tabla        
		columnas: ['id', 'nombreCliente', 'fecha', 'metodo', 'total'],
	
        alAbrirForm: () =>
            cargarSelect(
                'pedido-cliente',
                '/clientes',
                cliente => `${cliente.nombre} (${cliente.telefono})`
            ),
		// 3. Capturar los valores de tus <input> del HTML para enviarlos (POST / PUT)
        leerFormulario: () => ({
            clienteId: Number(document.getElementById('pedido-cliente').value) || null,
            metodo: document.getElementById('pedido-metodo').value,
            notas: document.getElementById('pedido-notas').value
        }),
		
		// 4. Cargar los valores del JSON en tus <input> al pulsar "Editar"
        rellenarFormulario: pedido => {
            document.getElementById('pedido-cliente').value = pedido.clienteId ?? '';
            document.getElementById('pedido-metodo').value = pedido.metodo ?? '';
            document.getElementById('pedido-notas').value = pedido.notas ?? '';
        },

        subCrud: {
            titulo: 'Pizzas del pedido',
            botonTexto: 'Pizzas',
            subRuta: 'pizzas',
            columnas: [
                'id',
                'nombre',
                'cantidad',
                'precioUnitario',
                'precioTotal'
            ],

            alAbrir: () =>
                cargarSelect(
                    'subSelect',
                    '/pizzas',
                    pizza => `${pizza.nombre} (${pizza.precio} €)`
                ),

            leerFormulario: () => ({
                pizzaId: Number(document.getElementById('subSelect').value) || null,
                cantidad: Number(document.getElementById('subCantidad').value) || null
            }),

            rellenarFormulario: linea => {
                document.getElementById('subSelect').value = linea.pizzaId ?? '';
                document.getElementById('subCantidad').value = linea.cantidad ?? '';
            }
        }
    });

    document.getElementById('btn-filtrar-metodo')
        .addEventListener('click', () => {
            const metodo = document.getElementById('filtro-metodo').value;

            if (metodo) {
                manager.cargarTodos(
                    `/pedidos/metodo/${encodeURIComponent(metodo)}`
                );
            } else {
                manager.cargarTodos();
            }
        });
});