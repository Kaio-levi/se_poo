/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;
import entidades.Compromisso;
import java.util.List;
/**
 *
 * @author kaiolevipollhein
 */
public interface ICRUDCompromisso {
    Compromisso inserir(Compromisso comp);
    Compromisso alterar(Compromisso comp);
    void deletar(int id);
    Compromisso consultar(int id);
    List<Compromisso> consultar();
}
