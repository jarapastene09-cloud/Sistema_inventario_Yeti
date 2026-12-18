Ficha de propuesta: Sistema de Inventario Yeti Integrantes:
Agustín Pastene
José Yáñez
Variante sorteada: Regla R2 | Interfaz I1
Nombre del negocio y descripción (3 a 5 líneas):
Sistema de Inventario Yeti (Inventario Arriendo Equipos) es un negocio dedicado al arriendo diario de esquís y tablas de snowboard. Hoy registra los préstamos de forma manual, lo que provoca desorden en el control de disponibilidad y errores en el cobro de accesorios. Necesita una aplicación de escritorio con interfaz de tema invernal (tonos azules y claros) para registrar los equipos en arriendo, conocer su estado y calcular el costo diario de cada servicio.
Elemento principal, sus datos comunes y sus tipos, con los datos propios de cada tipo y su rango o lista de opciones (C1):
•	Equipo: con código único, marca, modelo e indicador de casco (sí o no).
•	Esquí: tipo (Estándar o Performance) e indicador de guantes (sí o no).
•	Snowboard: tipo (All-Mountain o Freestyle) e indicador de muñequeras (sí o no).
Valor calculado y regla de cálculo de cada tipo (C2):
Costo diario de arriendo en pesos chilenos (CLP).
•	Esquí: $20.000 por día, más $6.000 si incluye guantes (el casco no tiene costo adicional).
•	Snowboard: $25.000 por día, más $5.000 si incluye muñequeras (el casco no tiene costo adicional).
Comportamiento común y tipos que lo comparten (C3):
Los tipos Esquí y Snowboard implementan la interfaz Arrendable, la cual define los métodos para actualizar el equipo, validar su disponibilidad, calcular el costo del arriendo diario, registrar el arriendo, registrar la devolución y obtener el detalle del equipo.
Entidad relacionada y sus datos (C4):
Cliente, con RUT (validado con dígito verificador), nombre completo y teléfono de 9 dígitos. Un cliente puede tener varios equipos asociados.
Identificador único: formato y dos ejemplos válidos (C5):
Código del equipo compuesto por dos letras mayúsculas y tres dígitos. Ejemplos válidos: EQ101 y SB205.
Valores del estado, en orden (C6):
Disponible, Arrendado y Devuelto, en ese orden (todo equipo nuevo se registra inicialmente como Disponible).
Para las variantes: límite de elementos por entidad relacionada (R2) y requisito de interfaz (I1):
Como máximo 3 esquís y 3 tablas de snowboard por cliente de forma independiente; si un registro supera el límite correspondiente, se rechaza indicando el motivo (R2). Todas las vistas usan una hoja de estilos propia con tema invernal en tonos azules y claros acorde al contexto (I1).
	
