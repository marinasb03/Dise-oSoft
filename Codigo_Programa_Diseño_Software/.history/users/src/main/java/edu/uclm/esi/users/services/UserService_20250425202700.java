package edu.uclm.esi.users.services;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import edu.uclm.esi.users.dao.TokensDao;
import edu.uclm.esi.users.dao.UserDao;
import edu.uclm.esi.users.model.Token;
import edu.uclm.esi.users.model.User;

@Service
public class UserService {
    @Autowired
    private UserDao userDao;
    @Autowired
    private TokensDao tokensDao;
    
    public String login(String email, String pwd) throws Exception {
        User user = this.userDao.findByEmail(email);
        if (user == null || !BCrypt.checkpw(pwd, user.getPwd())) {
            throw new Exception("Credenciales incorrectas");
        }
    
        Token token = new Token();  
        token.setUserId(user.getId());
        user.setToken(token);
        token.incrementarTiempo();
        this.tokensDao.save(token);
    
        return user.getId();
    }
    

    public void registrar(String email, String pwd) throws Exception {
        if (this.userDao.findByEmail(email) != null) {
            throw new Exception("El usuario ya existe");
        }
    
        String contraseñaEncriptada = BCrypt.hashpw(pwd, BCrypt.gensalt());
        User user = new User();
        user.setEmail(email);
        user.setPwd(contraseñaEncriptada);
        this.userDao.save(user);
    }
    

    public void saveTransaction(String userId, String transactionId) throws Exception {
        User user = this.userDao.findById(userId).orElseThrow(() -> 
            new Exception("Usuario no encontrado")
        );
        user.setTransactionId(transactionId);
        this.userDao.save(user);
    }

    public String getTransaction(String userId) throws Exception {
        User user = this.userDao.findById(userId).orElseThrow(() -> 
            new Exception("Usuario no encontrado")
        );
        String transactionId = user.getTransactionId();
        if (transactionId == null) {
            throw new Exception("No hay transaction asociado al usuario");
        }
        return transactionId;
    }


    public void recuperarPwd(String email, String pwd, String pwdNueva) throws Exception {
        User user = this.userDao.findByEmail(email);
        if (user == null || !BCrypt.checkpw(pwd, user.getPwd())) {
            throw new Exception("Credenciales incorrectas");
        }
        String contraseñaEncriptada = BCrypt.hashpw(pwdNueva, BCrypt.gensalt());
        if(user.getPwd().equals(contraseñaEncriptada)) {
            throw new Exception("La nueva contraseña no puede ser la misma que la anterior");
        }
        user.setPwd(contraseñaEncriptada);
        this.userDao.save(user);
    }

}

    




