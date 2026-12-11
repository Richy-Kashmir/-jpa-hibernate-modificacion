package me.accesodatos.hibernate;

import me.accesodatos.hibernate.menu.MenuPrincipal;

// ----------Clase principal: solo arranca el menú------------
public class Hibernate {

    public static void main(String[] args) {
        MenuPrincipal menu = new MenuPrincipal("hibernate_pu", args);
        menu.iniciar();
    }
}
