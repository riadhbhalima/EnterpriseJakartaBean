package tn.enis.service;

import javax.ejb.Remote;

@Remote
public interface HelloRemote {
	String sayHello(String s);

}
