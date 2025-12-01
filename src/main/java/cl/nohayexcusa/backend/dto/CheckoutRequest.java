package cl.nohayexcusa.backend.dto;

import java.util.List;

public class CheckoutRequest {
    private String email;
    private List<CartItemDto> items;

    public CheckoutRequest() {}

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<CartItemDto> getItems() { return items; }
    public void setItems(List<CartItemDto> items) { this.items = items; }
}