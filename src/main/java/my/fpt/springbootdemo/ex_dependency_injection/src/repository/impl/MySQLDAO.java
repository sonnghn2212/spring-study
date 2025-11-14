package my.fpt.springbootdemo.ex_dependency_injection.src.repository.impl;

import my.fpt.springbootdemo.ex_dependency_injection.src.repository.AbstractDAO;

public class MySQLDAO implements AbstractDAO {

    @Override
    public void insert() {
        System.out.println("MySQL insert");
    }

    @Override
    public void delete() {
        System.out.println("MySQL delete");
    }

    @Override
    public void update() {
        System.out.println("MySQL update");
    }
}
