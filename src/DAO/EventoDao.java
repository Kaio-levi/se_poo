/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import entidades.Evento;
import interfaces.ICRUDevento;
import java.util.List;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import utils.ConectaDB;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
/**
 *
 * @author kaio_pollhein
 */
public class EventoDao implements ICRUDevento{

    @Override
    public Evento inserir(Evento evt) {
        try{
            String sql =  "insert into tb_evento(nomelocal, endereco, nomeresponsavel, celularresponsavel, emailresponsavel)values(?,?,?,?,?)";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setString(1, evt.getNomeLocal());
            stm.setString(2, evt.getEndereco());
            stm.setString(3, evt.getNomeResponsavel());
            stm.setString(4, evt.getCelularResponsavel());
            stm.setString(5, evt.getEmailResponsavel());
            stm.execute();
            return evt;
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(null, ex.getMessage());
            return null;
        }
    }

    @Override
    public Evento alterar(Evento evt) {
        try{
            String sql = "UPDATE tb_evento SET nomelocal = ?, endereco = ?, nomeresponsavel = ?, celularResponsavel = ?, emailresponsavel = ? WHERE id = ?";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setString(1, evt.getNomeLocal());
            stm.setString(2, evt.getEndereco());
            stm.setString(3, evt.getNomeResponsavel());
            stm.setString(4, evt.getCelularResponsavel());
            stm.setString(5, evt.getEmailResponsavel());
            stm.setInt(6, evt.getId());
            stm.executeUpdate();
            
            return evt;
        }catch (SQLException ex){
            JOptionPane.showMessageDialog(null, ex.getMessage());
            return null;
        }
    }

    @Override
    public void deletar(int id) {
        try{
            String sql = "DELETE FROM tb_evento WHERE id = ?";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setInt(1, id);
            stm.executeUpdate();
            
        } catch (SQLException ex){
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
    }

    @Override
    public Evento consultar(int id) {
        Evento evt = new Evento();
        try {
            String sql = "select * from tb_evento where id = ?";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();
            
            if(rs.next()){
                evt.setId(rs.getInt("id"));
                evt.setNomeLocal(rs.getString("nomelocal"));
                evt.setEndereco(rs.getString("endereco"));
                evt.setNomeResponsavel(rs.getString("nomeresponsavel"));
                evt.setCelularResponsavel(rs.getString("celularresponsavel"));
                evt.setEmailResponsavel(rs.getString("emailresponsavel"));
           }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage());
        }
        return evt;
    }

    @Override
    public List<Evento> consultar() {
        List<Evento> eventos = new ArrayList<>();
        try {
            String sql = "select * from tb_evento";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            ResultSet rs = stm.executeQuery();
            while(rs.next()){
                Evento evt = new Evento();
                evt.setId(rs.getInt("id"));
                evt.setNomeLocal(rs.getString("nomelocal"));
                evt.setEndereco(rs.getString("endereco"));
                evt.setNomeResponsavel(rs.getString("nomeresponsavel"));
                evt.setCelularResponsavel(rs.getString("celularresponsavel"));
                evt.setEmailResponsavel(rs.getString("emailresponsavel"));
                eventos.add(evt);
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage());
        }
        return eventos; 
    }
    
}
