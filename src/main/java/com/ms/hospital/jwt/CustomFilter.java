//package com.ms.hospital.jwt;
//
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//import java.util.ArrayList;
//
//@Component
//@RequiredArgsConstructor
//public class CustomFilter extends OncePerRequestFilter {
//
//
//    private final JWTService jwtService;
//
//
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
//            throws ServletException, IOException {
//
//        String path = request.getRequestURI();
//
//        if (path.equals("/api/v1/users/register") || path.equals("/api/v1/users/login") || path.equals("/api/v1/users/updatePassword")||path.equals("/invite-ui/get")) {
//            filterChain.doFilter(request, response);
//            return;
//        }
//
//        try {
//            String token = getTokenFromRequest(request);
//
//            if (token == null) {
//                writeErrorResponse(response, "Token yoxdur və ya düzgün deyil");
//                return;
//            }
//
//            Long userId;
//            String username = null;
//
//            if (path.equals("/api/v1/otp/createAndSend") ||
//                    path.equals("/api/v1/otp/verify") ||
//                    path.equals("/api/v1/users/setPassword")) {
//
//                userId = jwtService.extractUserIdFromRegisterToken(token);
//
//            } else {
//                if (jwtService.isTokenValid(token)) {
//                    writeErrorResponse(response, "Token düzgün deyil və ya vaxtı keçib");
//                    return;
//                }
//
//                username = jwtService.extractUsername(token);
//                userId = jwtService.extractUserId(token);
//            }
//
//            HospitalPrincipal customPrincipal = new HospitalPrincipal(userId, username);
//
//            UsernamePasswordAuthenticationToken authentication =
//                    new UsernamePasswordAuthenticationToken(customPrincipal, null, new ArrayList<>());
//
//            SecurityContextHolder.getContext().setAuthentication(authentication);
//
//            filterChain.doFilter(request, response);
//        } catch (io.jsonwebtoken.ExpiredJwtException ex) {
//
//            writeErrorResponse(response, "Tokenin vaxtı keçib");
//        } catch (Exception ex) {
//            writeErrorResponse(response, "Token yoxlanışı zamanı xəta baş verdi");
//        }
//    }
//
//
//    private void writeErrorResponse(HttpServletResponse response, String message) throws IOException {
//        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//        response.setContentType("application/json; charset=UTF-8");
//        response.getWriter().write("""
//                    {
//                        "error": "JWT error",
//                        "message": "%s",
//                        "timeStamp": "%s",
//                        "status": 401
//                    }
//                """.formatted(message, java.time.LocalDateTime.now()));
//    }
//
//
//    private String getTokenFromRequest(HttpServletRequest request) {
//        String bearerToken = request.getHeader("Authorization");
//        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
//            return bearerToken.substring(7);
//        }
//        return null;
//    }
//}
//
