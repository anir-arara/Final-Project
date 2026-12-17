package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AddressTest {
    @Test
    public void acceptsValidPostalCodes() {
        assertTrue(Address.isPostalCodeValid("A1B2C3"));
        assertTrue(Address.isPostalCodeValid("h4l3x9"));
    }

    @Test
    public void rejectsInvalidPostalCodes() {
        assertFalse(Address.isPostalCodeValid(null));
        assertFalse(Address.isPostalCodeValid(""));
        assertFalse(Address.isPostalCodeValid("A1B2C"));
        assertFalse(Address.isPostalCodeValid("A1B2C33"));
        assertFalse(Address.isPostalCodeValid("1A2B3C"));
        assertFalse(Address.isPostalCodeValid("AAB2C3"));
        assertFalse(Address.isPostalCodeValid("A1B2CC"));
    }

    @Test
    public void constructorUppercasesAValidPostalCode() {
        Address address = new Address(5, "Main Street", "Montreal", Province.QC, "h4l3x9");
        assertEquals("H4L3X9", address.getPostalCode());
        assertEquals(5, address.getStreetNo());
        assertEquals("Main Street", address.getStreet());
        assertEquals("Montreal", address.getCity());
        assertEquals(Province.QC, address.getProvince());
    }

    @Test
    public void constructorSetsEverythingToNullWithAnInvalidPostalCode() {
        Address address = new Address(5, "Main Street", "Montreal", Province.QC, "123");
        assertEquals(0, address.getStreetNo());
        assertNull(address.getStreet());
        assertNull(address.getCity());
        assertNull(address.getProvince());
        assertNull(address.getPostalCode());
    }

    @Test
    public void setterOnlyAssignsAValidPostalCode() {
        Address address = new Address(5, "Main Street", "Montreal", Province.QC, "H4L3X9");
        address.setPostalCode("bad");
        assertEquals("H4L3X9", address.getPostalCode());
        address.setPostalCode("a1b2c3");
        assertEquals("A1B2C3", address.getPostalCode());
    }

}
