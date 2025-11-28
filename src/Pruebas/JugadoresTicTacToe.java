/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lab8_Clases;

/**
 *
 * @author jenniferbueso
 */
public class JugadoresTicTacToe {
    private String jugador1, jugador2, turno;
    
    public JugadoresTicTacToe(String jugadorX, String jugadorO) {
        jugador1 = jugadorX;
        jugador2 = jugadorO;
        this.turno = turno;
    }

    public String getJugador1() {
        return jugador1;
    }

    public void setJugador1(String jugador1) {
        this.jugador1 = jugador1;
    }

    public String getJugador2() {
        return jugador2;
    }

    public void setJugador2(String jugador2) {
        this.jugador2 = jugador2;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }
    
    
}
