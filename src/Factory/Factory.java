package Factory;

import DAO.DAO;
import Entity.Entity;
import java.sql.*;
import javax.swing.JOptionPane;



/**
 *
 * @author Oscar Josue
 */
public class Factory {
    
    DAO conn = new DAO("t_productos");
    
    Statement st = null;
    ResultSet rs = null;
    Connection c;
    
    public Entity search(String id){
     
        Entity entity = new Entity();
        
        try{
            
            c = conn.getConn();
            st = c.createStatement();
            rs = st.executeQuery("SELECT * FROM productos WHERE id='" + id + "'");
            
            while(rs.next()){
                
                entity.setId(rs.getString("id"));
                entity.setNombre(rs.getString("nombre"));
                entity.setPrecio(rs.getString("precio"));
                entity.setCantidad(rs.getString("cantidad"));
                entity.setCategoria(rs.getString("categoria"));
                entity.setExist(true);
            }
            
        }catch(Exception e){
            JOptionPane.showMessageDialog(null,"Ocurrio un error en la busqueda:"+ e.getMessage());
        }

        return entity; 
    }
    
    public boolean insert(Entity entity){
  boolean success = false;

    try{
        c = conn.getConn();

        String query = "INSERT INTO productos (id, nombre,precio,cantidad,categoria) VALUES (?, ?, ?, ?, ?)";
        java.sql.PreparedStatement ps = c.prepareStatement(query);

        ps.setString(1, entity.getId());
        ps.setString(2, entity.getNombre());
        ps.setString(3, entity.getPrecio());
        ps.setString(4, entity.getCantidad());
        ps.setString(5, entity.getCategoria());
        
        

        int filas = ps.executeUpdate();

        if(filas > 0){
            success = true;
        }

    }catch(SQLException e){
        JOptionPane.showMessageDialog(null,"Ocurrio Un Error al Insert: " + e.getMessage());
    }

    return success;
    }
    
    public boolean update(Entity entity){
     
     boolean success = false;
     String query = "";
     
     try{
         
         c = conn.getConn();
         st = c.createStatement();
         
        query += "UPDATE productos SET ";
        query += "id='" + entity.getId() + "', ";
        query += "nombre='" + entity.getNombre() + "', ";
        query += "precio=" + entity.getPrecio() + ", ";
        query += "cantidad=" + entity.getCantidad() + ", ";
        query += "categoria='" + entity.getCategoria() + "' ";
        query += "WHERE id='" + entity.getId() + "'";
         
         st.execute(query);
         success = true;
         
     }catch(SQLException e){
         JOptionPane.showMessageDialog(null, "Ocurrio un error al actualizar"+e.getMessage());
     }
     return success;
    }
    
    public boolean delete(String id){
        boolean success = false;
        String query = "";
        
        
        try{
            
            c = conn.getConn();
            st = c.createStatement();
            
            query += "DELETE FROM productos WHERE id='"+ id + "'";
            
            st.execute(query);
            success = true;
            
            
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, "Ocurrio un error al actualizar"+e.getMessage());
        }
        return success;
    }
}

