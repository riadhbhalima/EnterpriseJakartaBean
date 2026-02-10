package tn.enis.service;

import javax.ejb.Stateless;

/**
 * Session Bean implementation class HelloBean
 */
@Stateless
public class HelloBean implements HelloRemote {
	private int compteur;

	@Override
	public String sayHello(String s) {
		compteur++;
		System.out.println("compteur = " + compteur);
		return "Hello " + s;
	}

}
