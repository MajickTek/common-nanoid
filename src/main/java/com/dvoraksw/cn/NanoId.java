package com.dvoraksw.cn;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.stream.IntStream;

/** The class implements NanoId generator. */
public class NanoId {
  private static final String SECURE_RANDOM_ALGORITHM = "DRBG";
  private static final int DEFAULT_LENGTH = 21;
  private static final String DEFAULT_ALPHABET =
      "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_";
  private static final SecureRandom secureRandom = SecureRandom.getInstance(SECURE_RANDOM_ALGORITHM);

  /**
   * Creates a new instance of the NanoId generator.
   *
   * @since 0.1.0
   */
  protected NanoId() {}

  /**
   * Returns a URL-friendly NanoId with a length of 21 characters."
   *
   * @return String containing NanoId
   * @since 0.1.0
   */
  public static String next() {
    return next(DEFAULT_LENGTH, DEFAULT_ALPHABET);
  }

  /**
   * Returns a NanoId with custom settings."
   *
   * @param length Desired length of NanoId
   * @param alphabet Character sequence for generating NanoId
   * @return String containing NanoId
   * @since 0.1.0
   */
  public static String next(int length, String alphabet) {
    try {
      // Generating nanoid with custom settings
      var chars = alphabet.toCharArray();
      
      var nanoID = new char[length];

      for(int i = 0; i < this.length; i++) {
			  nanoID[i] = chars[random.nextInt(chars.length)];
		  }
      
      return String.copyValueOf(nanoID);
    } catch (NoSuchAlgorithmException e) {
      // Handling errors
      throw new RuntimeException(e);
    }
  }
}
