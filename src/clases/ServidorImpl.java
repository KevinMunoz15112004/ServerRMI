package clases;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;

public class ServidorImpl extends UnicastRemoteObject implements Servidor {
    private static ArrayList<Persona> listpersonas(){
        ArrayList<Persona> lista = new ArrayList<>();
        lista.add(new Persona(1, "Juan Perez", "fghnfjnf", "fhdfh", 570.0));
        lista.add(new Persona(1, "Juan Perez", "fghnfjnf", "fhdfh", 570.0));
        lista.add(new Persona(1, "Juan Perez", "fghnfjnf", "fhdfh", 570.0));
        lista.add(new Persona(1, "Juan Perez", "fghnfjnf", "fhdfh", 570.0));
        lista.add(new Persona(1, "Juan Perez", "fghnfjnf", "fhdfh", 570.0));
        lista.add(new Persona(1, "Juan Perez", "fghnfjnf", "fhdfh", 570.0));
        return lista;
    }

    private static String getPersona(int id){
        return "Nombre: "+listpersonas().get(id-1).getNombre() + "\n"
                +"Correo: "+listpersonas().get(id-1).getCorreo() + "\n"
                +"Cargo: "+listpersonas().get(id-1).getCargo() + "\n"
                +"Sueldo: "+listpersonas().get(id-1).getSueldo();
    }

    public ServidorImpl() throws RemoteException {
        super();
    }

    @Override
    public String consultar(int id) throws Exception {
        if(id<listpersonas().size()+1){
            return getPersona(id);
        }else{
            return "No exisen datos del empleado";
        }
    }
}

