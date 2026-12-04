/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import entidades.Compromisso;
import entidades.Contato;
import entidades.Evento;
import interfaces.ICRUDCompromisso;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import utils.ConectaDB;

public class CompromissoDao implements ICRUDCompromisso {
    @Override
    public Compromisso inserir(Compromisso comp) {
        try {
            String sql = "INSERT INTO tb_compromisso (id_contato, id_evento, data, hora, observacao) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setInt(1, comp.getContato().getId());
            stm.setInt(2, comp.getEvento().getId());
            stm.setString(3, comp.getData());
            stm.setString(4, comp.getHora());
            stm.setString(5, comp.getObservacao());
            stm.execute();
            return comp;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
            return null;
        }
    }

    @Override
    public Compromisso alterar(Compromisso comp) {
        try {
            String sql = "UPDATE tb_compromisso SET id_contato = ?, id_evento = ?, data = ?, hora = ?, observacao = ? WHERE id = ?";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setInt(1, comp.getContato().getId());
            stm.setInt(2, comp.getEvento().getId());
            stm.setString(3, comp.getData());
            stm.setString(4, comp.getHora());
            stm.setString(5, comp.getObservacao());
            stm.setInt(6, comp.getId());
            stm.executeUpdate();
            return comp;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
            return null;
        }
    }

    @Override
    public void deletar(int id) {
        try {
            String sql = "DELETE FROM tb_compromisso WHERE id = ?";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setInt(1, id);
            stm.executeUpdate();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
    }

    @Override
    public Compromisso consultar(int id) {
        Compromisso comp = new Compromisso();
        try {
            String sql = "SELECT c.*, ct.nome AS nome_contato, ev.nomelocal AS nome_local " +
                         "FROM tb_compromisso c " +
                         "INNER JOIN tb_contatos ct ON c.id_contato = ct.id " +
                         "INNER JOIN tb_evento ev ON c.id_evento = ev.id " +
                         "WHERE c.id = ?";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();

            if (rs.next()) {
                Contato ct = new Contato();
                ct.setId(rs.getInt("id_contato"));
                ct.setNome(rs.getString("nome_contato"));

                Evento ev = new Evento();
                ev.setId(rs.getInt("id_evento"));
                ev.setNomeLocal(rs.getString("nome_local"));

                comp.setId(rs.getInt("id"));
                comp.setContato(ct);
                comp.setEvento(ev);
                comp.setData(rs.getString("data"));
                comp.setHora(rs.getString("hora"));
                comp.setObservacao(rs.getString("observacao"));
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage());
        }
        return comp;
    }

    @Override
    public List<Compromisso> consultar() {
        List<Compromisso> lista = new ArrayList<>();
        try {
            String sql = "SELECT c.*, ct.nome AS nome_contato, ev.nomelocal AS nome_local " +
                         "FROM tb_compromisso c " +
                         "INNER JOIN tb_contatos ct ON c.id_contato = ct.id " +
                         "INNER JOIN tb_evento ev ON c.id_evento = ev.id";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            ResultSet rs = stm.executeQuery();

            while (rs.next()) {
                Contato ct = new Contato();
                ct.setId(rs.getInt("id_contato"));
                ct.setNome(rs.getString("nome_contato"));

                Evento ev = new Evento();
                ev.setId(rs.getInt("id_evento"));
                ev.setNomeLocal(rs.getString("nome_local"));

                Compromisso comp = new Compromisso();
                comp.setId(rs.getInt("id"));
                comp.setContato(ct);
                comp.setEvento(ev);
                comp.setData(rs.getString("data"));
                comp.setHora(rs.getString("hora"));
                comp.setObservacao(rs.getString("observacao"));
                lista.add(comp);
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage());
        }
        return lista;
    }
}