# Sistema_inventario_Yeti
Proyecto de examen para la asignatura de Programación Orientada a Objetos
Integrantes: 
Agustin Pastene , Jose Yañez
Nombre de negocio y descripción en 3 a 5 líneas:
Sistema inventario Yeti
Yeti  es un sistema de inventario para registrar el arriendo  de  esquís, tablas de snowboard. Hoy registra en una planilla los equipos entregados a los visitantes, lo que provoca errores en el cobro de tarifas, códigos duplicados y extravío de equipamiento en temporada alta. Necesita una aplicación de escritorio para gestionar el inventario en arriendo, controlar su estado operativo y calcular el costo estimado de cada servicio.
●	Elemento principal Equipo (C1): código,  marca, modelo, stock, estado, precio base, incluye casco
Esquí: Tipo ski (pista o fuera de pista )incluye bastones.gama esquí (normal-prestige-demo) 
Snowboard: talla de tabla, tipo tabla, incluye guantes
●	Valor calculado (C2):
Esquí: costo estimado de arriendo por jornada. Esquí $28.000, más $10000  si incluye casco. gama ( prestige + 5000/ demo + 10000)
Snowboard: costo estimado de arriendo por jornada $30.000, más $10000  si incluye casco, park ( +5000).
●	Comportamiento común (C3):
Actualizar, validar disponibilidad, calcular costo arriendo, registrar arriendo, devolución y obtener detalle.
●	Entidad relacionada (C4): visitante, con RUT, nombre completo y teléfono de 9 dígitos. Un visitante puede arrendar varios equipos.
 
●	Identificador (C5): código de equipo. Esquís y tablas de snowboard: dos letras y tres dígitos (EQ-001/SN-001).

●	Estado (C6): Disponible, Arrendado y Devuelto, en ese orden.

●	Para las variantes: Arriendo diario. max 3  Ski por persona y max  3 Snow por persona.
Disponible -> Arriendo -> Devuelto.

●	Diseño libre: El comportamiento común (C3) y el esquema de la base de datos los define la pareja como parte de su diseño.
