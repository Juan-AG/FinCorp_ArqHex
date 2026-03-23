package com.fincorp;
import com.fincorp.domain.service.CreditApprovalService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CreditServiceTest{
@Test void ok(){assertEquals("APROBADO",new CreditApprovalService().evaluate(5000000,1000000));}
@Test void bad(){assertEquals("RECHAZADO",new CreditApprovalService().evaluate(2000000,1000000));}
}