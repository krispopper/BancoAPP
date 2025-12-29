package com.kristian.bancoapp.app.app;

import com.kristian.bancoapp.app.controller.MenuBanco;
import com.kristian.bancoapp.app.repository.Repositorio;
import com.kristian.bancoapp.app.service.BancoAppService;

import java.awt.*;

public class App {
    public static void main(String[] args) {
        Repositorio repositorio = new Repositorio();
        BancoAppService bancoApp = new BancoAppService(repositorio);
        MenuBanco menu = new MenuBanco(bancoApp);
        menu.menu();

    }
}
