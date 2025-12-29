package com.kristian.bancoapp.app.model;

public class ClaseTransaccion {
    private final int monto;
    private final int idTransaccion;
    private final TipoTransaccion tipoTransaccion;
    private final ClaseCuentaBancaria cuentaBancariaDestino;
    private final ClaseCuentaBancaria cuentaBancariaOrigen;

    public ClaseTransaccion(int monto, TipoTransaccion tipoTransaccion, ClaseCuentaBancaria numeroCuentaBancariaDestino, int idTransaccion, ClaseCuentaBancaria cuentaBancariaOrigen) {
        this.monto = monto;
        this.tipoTransaccion = tipoTransaccion;
        this.cuentaBancariaDestino = numeroCuentaBancariaDestino;
        this.idTransaccion = idTransaccion;
        this.cuentaBancariaOrigen = cuentaBancariaOrigen;
    }
    public int getMonto() {
        return monto;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Transacción ID: ").append(idTransaccion)
                .append(" | Tipo: ").append(tipoTransaccion)
                .append(" | Monto: ").append(monto);
        if (cuentaBancariaDestino != null) {
            sb.append(" | Cuenta destino: ")
                    .append(cuentaBancariaDestino.getNumeroCuentaBancaria());
        }
        if (cuentaBancariaOrigen != null) {
            sb.append(" | Cuenta origen: ")
                    .append(cuentaBancariaOrigen.getNumeroCuentaBancaria());
        }


        return sb.toString();
    }

}
