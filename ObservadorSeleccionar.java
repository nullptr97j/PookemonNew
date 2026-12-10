// package io.github.utp.sistemas;

// import java.util.function.Consumer;

// import io.github.utp.ui.Elemento;

// public class ObservadorSeleccionar implements ObservadorElemento {
//     private Consumer<Elemento> consumidor;

//     public ObservadorSeleccionar(Consumer<Elemento> consumidor) {
//         this.consumidor = consumidor;
//     }

//     @Override 
//     public void onConfirmar(Elemento elemento) {}

//     @Override 
//     public void onSeleccionado(Elemento elemento) {
//         consumidor.accept(elemento);
//     }
// }