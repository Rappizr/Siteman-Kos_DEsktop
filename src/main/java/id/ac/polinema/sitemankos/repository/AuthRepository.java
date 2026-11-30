/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package id.ac.polinema.sitemankos.repository;

import id.ac.polinema.sitemankos.model.User;

/**
 *
 * @author mukha
 */
public interface AuthRepository {
    User login(String identifier, String pin, String role);
    User login(String identifier, String pin);
}
