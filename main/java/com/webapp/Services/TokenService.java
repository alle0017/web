package com.webapp.Services;

import java.util.Random;
import java.util.UUID;

import com.webapp.Beans.RequestContext;
import com.webapp.Exceptions.ParameterValidationException;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class TokenService {
      // one year
      private static final Integer MaxAge = 60 * 60 * 24 * 365;
      private static final String AuthTokenName = "Tiw_auth_cookie_v0.0";
      private static final char prefixLast = 'x';
      private static final char prefixFirst = 'y';
      private static final char endOfString = 'K';
      private static final char startOfString = 'H';

      /**
       * encrypt in simple way the user id into
       * random UID, that can be sent to the client
       * 
       * @param id id of the user
       * @return UID that contains infos about
       *         the user
       */
      private String getUIDFromId(int id) {
            Random rand = new Random();
            UUID uid = UUID.randomUUID();

            if (rand.nextInt() % 2 == 0) {
                  return prefixLast + uid.toString() + startOfString + id;
            } else {
                  return prefixFirst + id + endOfString + uid.toString();
            }
      }

      /**
       * convert a uid generated with
       * getUIDFromId method into user id.
       * 
       * @param uid string obtained by the token
       * @return the id of the user
       * @throws ParameterValidationException if any invalid string is passed
       */
      private int getIDStringFormUID(String uid) throws ParameterValidationException {
            if (uid == null || uid.isEmpty()) {
                  throw new ParameterValidationException("invalid uid. detected NULL");
            }

            switch (uid.charAt(0)) {
                  case prefixLast: {
                        String val = "";

                        for (int i = uid.length() - 1; i >= 0; i--) {

                              if (uid.charAt(i) == startOfString) {
                                    try {
                                          int id = Integer.parseInt(val);

                                          return id;
                                    } catch (Exception e) {
                                          throw new ParameterValidationException("invalid uid. detected " + uid);
                                    }
                              }

                              val = uid.charAt(i) + val;
                        }

                        throw new ParameterValidationException("invalid uid. detected " + uid);
                  }
                  case prefixFirst: {
                        String val = "";

                        for (int i = 0; i < uid.length(); i++) {

                              if (uid.charAt(i) == endOfString) {
                                    try {
                                          int id = Integer.parseInt(val);

                                          return id;
                                    } catch (Exception e) {
                                          throw new ParameterValidationException("invalid uid. detected " + uid);
                                    }
                              }

                              val = val + uid.charAt(i);
                        }

                        throw new ParameterValidationException("invalid uid. detected " + uid);
                  }
                  default:
                        throw new ParameterValidationException("invalid uid. detected " + uid);
            }
      }

      /**
       * checks if the user is authenticated with
       * a valid user id.
       * 
       * @param req
       * @return TRUE if the user can access
       *         the protected resource
       */
      public boolean validateRequest(HttpServletRequest req) {
            RequestContext ctx = new RequestContext(req);
            // if the session is new, check
            // if the user logged-in in a previous
            // session. in that case a cookie
            // is stored client side with its username
            // encrypted
            if (!req.getSession().isNew()) {
                  return ctx.hasUserId();
            }

            Cookie[] cookies = req.getCookies();

            if (cookies == null || cookies.length <= 0) {
                  return false;
            }

            for (int i = 0; i < cookies.length; i++) {
                  Cookie c = cookies[i];

                  if (c.getName().equals(AuthTokenName)) {
                        String userId = c.getValue();
                        // do stuff with the username ex. decrypt
                        try {
                              Integer id = getIDStringFormUID(userId);

                              ctx.setUserId(id);
                        } catch (Exception e) {
                              System.out.println("invalid token detected " + userId);

                              return false;
                        }

                        return true;
                  }
            }

            // no token found for the user
            return false;
      }

      /**
       * attaches valid token to the response
       * 
       * @param res    response to send to the client
       * @param userId the user id
       */
      public void createToken(HttpServletRequest req, HttpServletResponse res, int userId) {
            Cookie cookie = new Cookie(AuthTokenName, getUIDFromId(userId));

            new RequestContext(req).setUserId(userId);

            cookie.setHttpOnly(true);
            cookie.setMaxAge(MaxAge);
            cookie.setPath("/");
            res.addCookie(cookie);
      }

      /**
       * invalidate the token previously settled
       * 
       * @param res response to send to the client
       */
      public void deleteToken(HttpServletResponse res) {

            Cookie cookie = new Cookie(AuthTokenName, "");

            cookie.setHttpOnly(true);
            cookie.setPath("/");
            cookie.setMaxAge(0);
            res.addCookie(cookie);
      }
}
