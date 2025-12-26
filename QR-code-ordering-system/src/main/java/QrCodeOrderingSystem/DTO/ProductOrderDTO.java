package QrCodeOrderingSystem.DTO;

public class ProductOrderDTO {

        private String name;
        private int quantity; // câte bucăți dorește clientul

        // constructori, getter, setter
        public ProductOrderDTO() {}

        public ProductOrderDTO(String name, int quantity) {
            this.name = name;
            this.quantity = quantity;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }
    }

