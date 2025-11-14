package my.fpt.springbootdemo.ex_dependency_injection.src.repository.impl;

import my.fpt.springbootdemo.ex_dependency_injection.src.repository.AbstractDAO;

public class PostgreDAO implements AbstractDAO {

    @Override
    public void insert() {
        System.out.println("Postgre insert");
    }

    @Override
    public void delete() {
        System.out.println("Postgre delete");
    }

    @Override
    public void update() {
        System.out.println("Postgre update");
    }
}
