Proceso compra
	Definir articulo como caracter;
	Definir precio, pago, cambio, num_art, total como real;
	Escribir "Artículo:";
	Leer articulo;
	Escribir "Precio del artículo:";
	Leer precio;
	Escribir "Piezas compradas:";
	Leer num_art;
	total<-num_art*precio;
	Escribir "Pago recibido:";
	Leer pago;
	cambio<-pago-total;
	Escribir "El cambio es : $",cambio;
FinProceso
