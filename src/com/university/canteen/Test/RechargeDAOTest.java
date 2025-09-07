package com.university.canteen.Test;

import com.university.canteen.dao.RechargeDAO;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

public class RechargeDAOTest {
    private RechargeDAO rechargeDAO = new RechargeDAO();
    @Test
    public void test2() {
        int i = rechargeDAO.updateBalance("00001", new BigDecimal(100));
    }

    @Test
    public void test3() {
        int i = rechargeDAO.insertLog("00001", 1, new BigDecimal(100));
    }
}
