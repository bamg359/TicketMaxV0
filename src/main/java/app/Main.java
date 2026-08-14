package app;

import app.domain.User;

public class Main {

    public static void main(String[] args) {

        User user = new User();


        int id = 15;


        user.setId(id);

        System.out.println("Numero de usuario" + user.getId() );




    }
}
