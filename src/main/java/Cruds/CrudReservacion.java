/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Cruds;

import Pojos.PojoReservacion;
import com.mycompany.examenfinal23.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Paul Granados
 */
public class CrudReservacion {
     public void GuardarDatos(PojoReservacion pojoreservacion){
        String sql="INSERT INTO cita_medica_10 (ID_RESERVACION_10,ESTADO_10,NOMBRE_10,MONTO_10) values (?,?,?,?,)";
      try(Connection c=Conexion.getConexion();
    PreparedStatement ps=c.prepareStatement(sql)){

            ps.setInt(1, pojoreservacion.getReservacion());
            ps.setBoolean(2, true);
            ps.setString(3, pojoreservacion.getNombre());
            ps.setBigDecimal(4, pojoreservacion.getMonto());
            ps.execute();
            System.out.println("+++++REGISTRO INGRESADO+++++");
            
        }catch(SQLException e){
            System.out.println("ERROR AL INSERTAR "+e);
        }
    }
        
        public void ModificarDatos(PojoReservacion pojoreservacion){
        String sql="UPDATE reservacion_10 SET NOMBRE_10=?, MONTO_10=? WHERE ID_RESERVACION_10=?";
        try(Connection c=Conexion.getConexion();
              PreparedStatement ps=c.prepareStatement(sql);
                ){
            ps.setInt(1, pojoreservacion.getReservacion());
            ps.setString(2, pojoreservacion.getNombre());
            ps.setBigDecimal(3, pojoreservacion.getMonto());
            ps.execute();
            System.out.println("+++++REGISTRO ACTUALIZADO+++++");
            
        }catch(SQLException e){
            System.out.println("ERROR AL ACTUALIZAR "+e);
        }
    }
        
        public void AnularDatos(PojoReservacion pojoreservacion){
        String sql="UPDATE reservacion_10 SET ESTADO_10=0 WHERE ID_RESERVACION_10=?";
        try (Connection c=Conexion.getConexion();
                PreparedStatement ps=c.prepareStatement(sql);
                ){
            ps.setInt(1, pojoreservacion.getReservacion());
            ps.execute();
            System.out.println("--REGISTRO ANULADO--");
            
        }catch(SQLException e){
            System.out.println("ERROR AL ANULAR "+e);
        }
    }
        
        public void EliminarDatos(PojoReservacion pojoreservacion){
        String sql="DELETE FROM reservacion_10 WHERE ID_RESERVACION_10=?";
        try(Connection c=Conexion.getConexion();
                PreparedStatement ps=c.prepareStatement(sql);
                ){
            ps.setInt(1, pojoreservacion.getReservacion());
            ps.execute();
            System.out.println("---REGISTRO ELIMINADO---");
        }catch(SQLException e){
            System.out.println("--ERROR AL ELIMINAR--");
        }
    }
        
        public List<PojoReservacion>Mostrar(){
        List<PojoReservacion>lista=new ArrayList<>();
        String sql="SELECT * FROM reservacion ORDER BY ID_RESERVACION_10 desc";
        try(Connection c=Conexion.getConexion();
                PreparedStatement ps=c.prepareStatement(sql);
                ResultSet rs=ps.executeQuery();
                ){
            while(rs.next()){
                PojoReservacion pojoreservacion=new PojoReservacion();
                pojoreservacion.setReservacion(rs.getInt("ID_RESERVACION_10"));
                pojoreservacion.setNombre(rs.getString("NOMBRE_10"));
                pojoreservacion.setMonto(rs.getBigDecimal("MONTO_10"));
                lista.add(pojoreservacion);
            }
            System.out.println("MOSTRANDO DATOS...");
        }catch(SQLException e){
            System.out.println("--ERROR AL MOSTRAR--"+e);
        }
        return lista;
    }
    
}
