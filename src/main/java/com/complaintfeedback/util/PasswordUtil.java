package com.complaintfeedback.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

public class PasswordUtil {
	
	 private static final SecureRandom RNG = new SecureRandom();


	 public static String hash(String raw){
		    byte[] salt = new byte[16]; RNG.nextBytes(salt);
		    String saltB64 = Base64.getEncoder().encodeToString(salt);
		    return saltB64 + ":" + sha256(saltB64 + raw);
		  }
		  public static boolean matches(String raw, String stored){
		    String[] p = stored.split(":");
		    if(p.length!=2) return false;
		    String saltB64 = p[0], hash = p[1];
		    return sha256(saltB64 + raw).equals(hash);
		  }
		  private static String sha256(String s){
		    try {
		      MessageDigest md = MessageDigest.getInstance("SHA-256");
		      byte[] d = md.digest(s.getBytes(StandardCharsets.UTF_8));
		      return Base64.getEncoder().encodeToString(d);
		    } catch(Exception e){ throw new RuntimeException(e); }
		  }
		}
