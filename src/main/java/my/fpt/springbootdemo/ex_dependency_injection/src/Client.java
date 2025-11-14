package my.fpt.springbootdemo.ex_dependency_injection.src;

import my.fpt.springbootdemo.ex_dependency_injection.src.repository.AbstractDAO;

public class Client {
    AbstractDAO dao;

    public Client() {
        dao = FactoryDAO.getDAO();
    }

    public AbstractDAO getDAO() {
        return dao;
    }

    public void setDAO(AbstractDAO dao) {
        this.dao = dao;
    }

    public void execute() {
        dao.insert();
        dao.update();
        dao.delete();
    }
}
