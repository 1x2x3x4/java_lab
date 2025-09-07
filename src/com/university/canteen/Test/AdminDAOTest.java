package com.university.canteen.Test;

import com.university.canteen.dao.AdminDAO;
import com.university.canteen.dao.impl.AdminDAOImpl;
import org.junit.jupiter.api.Test;

public class AdminDAOTest {

    private AdminDAO adminDAO = new AdminDAOImpl();

    @Test
    public void testGetAdmin() throws Exception {
        System.out.println(adminDAO.login("root", "root"));
    }
}
