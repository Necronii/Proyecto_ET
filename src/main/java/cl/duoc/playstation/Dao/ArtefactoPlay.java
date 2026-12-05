package cl.duoc.playstation.Dao;

import cl.duoc.playstation.model.DispositivoPlayStation;
import java.util.List;


public interface ArtefactoPlay {

    List<DispositivoPlayStation> obtenerTodos() throws PersistenciaException;

    void insertar(DispositivoPlayStation dispositivo) throws PersistenciaException;

    void actualizar(DispositivoPlayStation dispositivo) throws PersistenciaException;

    void eliminar(int id) throws PersistenciaException;
}
