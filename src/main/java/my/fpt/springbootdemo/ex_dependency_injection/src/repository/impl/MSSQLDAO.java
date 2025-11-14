package my.fpt.springbootdemo.ex_dependency_injection.src.repository.impl;

import my.fpt.springbootdemo.ex_dependency_injection.src.repository.AbstractDAO;

public class MSSQLDAO implements AbstractDAO {

    @Override
    public void insert() {
        System.out.println("MSSQL insert");
    }

    @Override
    public void delete() {
        System.out.println("MSSQL delete");
    }

    @Override
    public void update() {
        System.out.println("MSSQL update");
    }

}
