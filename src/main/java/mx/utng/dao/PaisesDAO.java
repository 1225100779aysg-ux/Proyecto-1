package mx.utng.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import mx.utng.database.Conexion;
import mx.utng.Pais;

public class PaisesDAO {

    public boolean insertar(Pais paisObj) {
        String sql = "INSERT INTO tb_paises (pais, capital, poblacion, moneda) VALUES (?, ?, ?, ?)";
        try (Connection con = Conexion.conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, paisObj.getPais());
            ps.setString(2, paisObj.getCapital());
            ps.setInt(3, paisObj.getPoblacion());
            ps.setString(4, paisObj.getMoneda());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean actualizar(Pais paisObj) {
        String sql = "UPDATE tb_paises SET pais=?, capital=?, poblacion=?, moneda=? WHERE id_pais=?";
        try (Connection con = Conexion.conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, paisObj.getPais());
            ps.setString(2, paisObj.getCapital());
            ps.setInt(3, paisObj.getPoblacion());
            ps.setString(4, paisObj.getMoneda());
            ps.setInt(5, paisObj.getIdPais());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM tb_paises WHERE id_pais=?";
        try (Connection con = Conexion.conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar país: " + e.getMessage());
            return false;
        }
    }

    public Pais buscar(int id) {
        String sql = "SELECT * FROM tb_paises WHERE id_pais=?";
        try (Connection con = Conexion.conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Pais p = new Pais();
                p.setIdPais(rs.getInt("id_pais"));
                p.setPais(rs.getString("pais"));
                p.setCapital(rs.getString("capital"));
                p.setPoblacion(rs.getInt("poblacion"));
                p.setMoneda(rs.getString("moneda"));
                return p;
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar país: " + e.getMessage());
        }
        return null;
    }

    public List<Pais> listar() {
        List<Pais> lista = new ArrayList<>();
        String sql = "SELECT * FROM tb_paises";
        try (Connection con = Conexion.conectar();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Pais p = new Pais();
                p.setIdPais(rs.getInt("id_pais"));
                p.setPais(rs.getString("pais"));
                p.setCapital(rs.getString("capital"));
                p.setPoblacion(rs.getInt("poblacion"));
                p.setMoneda(rs.getString("moneda"));
                lista.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar países: " + e.getMessage());
        }
        return lista;
    }
}