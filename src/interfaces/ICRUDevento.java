/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;
import entidades.Evento;
import java.util.List;
/**
 *
 * @author kaio_pollhein
 */
public interface ICRUDevento {
    Evento inserir(Evento evt);
    Evento alterar(Evento evt);
    void deletar(int id);
    Evento consultar(int id);
    List<Evento> consultar();
}
