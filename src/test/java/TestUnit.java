import model.entities.*;
import model.enums.BloodType;
import model.enums.OrderStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ModelTest {

    private BloodBank bloodBank;
    private Donor donor;
    private Hospital hospital;
    private Order order;
    private OrderItem orderItem;
    private BloodStock bloodStock;

    @BeforeEach
    void setUp() {
        bloodBank = new BloodBank("BB001", "Malang Blood Bank");

        donor = new Donor("D001", "Budi Santoso", 25, 65.0,
                BloodType.A_POS, LocalDate.now().minusMonths(4), "08123456789");

        hospital = new Hospital("H001", "RS Sehat", "0341123456");

        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem(BloodType.A_POS, 5));
        order = new Order("ORD001", hospital, items, LocalDate.now());

        orderItem = new OrderItem(BloodType.B_POS, 3);
        bloodStock = new BloodStock(BloodType.O_NEG, 10);
    }

    @Test
    @DisplayName("BloodBank - Constructor dan Getter")
    void testBloodBank() {
        assertEquals("BB001", bloodBank.getId());
        assertEquals("Malang Blood Bank", bloodBank.getName());
        assertNotNull(bloodBank.getBloodStocks());
        assertEquals(8, bloodBank.getBloodStocks().size());
    }

    @Test
    @DisplayName("Donor - Constructor, Getter, dan Setter")
    void testDonor() {
        assertEquals("D001", donor.getId());
        assertEquals("Budi Santoso", donor.getName());
        assertEquals(25, donor.getAge());
        assertEquals(65.0, donor.getWeight());
        assertEquals(BloodType.A_POS, donor.getBloodType());
        assertNotNull(donor.getLastDonationDate());
        assertEquals("08123456789", donor.getPhone());

        // Test Setter
        donor.setLastDonationDate(LocalDate.now());
        assertEquals(LocalDate.now(), donor.getLastDonationDate());
    }

    @Test
    @DisplayName("Hospital - Constructor dan Getter")
    void testHospital() {
        assertEquals("H001", hospital.getId());
        assertEquals("RS Sehat", hospital.getName());
        assertEquals("0341123456", hospital.getPhone());
    }

    @Test
    @DisplayName("Order - Constructor, Getter, dan Status")
    void testOrder() {
        assertEquals("ORD001", order.getId());
        assertNotNull(order.getHospital());
        assertEquals(1, order.getOrderItems().size());
        assertNotNull(order.getOrderDate());
        assertEquals(OrderStatus.PENDING, order.getStatus());

        // Test Setter Status
        order.setStatus(OrderStatus.FULFILLED);
        assertEquals(OrderStatus.FULFILLED, order.getStatus());
    }

    @Test
    @DisplayName("OrderItem - Constructor dan Getter")
    void testOrderItem() {
        assertEquals(BloodType.B_POS, orderItem.getBloodType());
        assertEquals(3, orderItem.getQuantity());
    }

    @Test
    @DisplayName("BloodStock - Constructor, Getter, dan Setter")
    void testBloodStock() {
        assertEquals(BloodType.O_NEG, bloodStock.getBloodType());
        assertEquals(10, bloodStock.getQuantity());

        bloodStock.setQuantity(15);
        assertEquals(15, bloodStock.getQuantity());
    }

    @Test
    @DisplayName("BloodType Enum - Semua value tersedia")
    void testBloodTypeEnum() {
        assertEquals(8, BloodType.values().length);
        assertNotNull(BloodType.A_POS);
        assertNotNull(BloodType.O_NEG);
    }

    @Test
    @DisplayName("OrderStatus Enum")
    void testOrderStatusEnum() {
        assertEquals(3, OrderStatus.values().length);
        assertNotNull(OrderStatus.PENDING);
        assertNotNull(OrderStatus.FULFILLED);
        assertNotNull(OrderStatus.REJECTED);
    }
}