package org.entities;

import javax.security.auth.kerberos.KerberosTicket;

public class user {

    private String name;

    private String password;

    private String hashpassword;

    private List<Ticket> ticketsBooked ;

    private String userId;

}
