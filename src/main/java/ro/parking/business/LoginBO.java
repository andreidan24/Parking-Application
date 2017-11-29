package ro.parking.business;

import java.security.Key;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.jose4j.json.internal.json_simple.JSONObject;
import org.jose4j.jwe.ContentEncryptionAlgorithmIdentifiers;
import org.jose4j.jwe.JsonWebEncryption;
import org.jose4j.jwe.KeyManagementAlgorithmIdentifiers;
import org.jose4j.keys.AesKey;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Util.BOException;
import ro.parking.datastructures.LoginInfo;
import ro.parking.repository.UserRepository;

@Service
public class LoginBO {

	@Autowired
	private UserRepository userRepo;

	public boolean login(LoginInfo loginInfo) {
		String username = loginInfo.getUserName();
		System.out.println(username);
		if (userRepo.findUserbyUsername(username) == null) {
			return false;
		} else {
			return true;
		}
	}

	@SuppressWarnings("unchecked")
	public String generateAccessToken(LoginInfo login) throws BOException {
		try {
			Key key = new AesKey("FortecParkin123".getBytes());
			JsonWebEncryption jwe = new JsonWebEncryption();
			DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
			Date date = new Date();

			JSONObject obj = new JSONObject();
			obj.put("user_name", login.getUserName());
			obj.put("date", dateFormat.format(date));

			jwe.setPayload(obj.toJSONString());
			jwe.setAlgorithmHeaderValue(KeyManagementAlgorithmIdentifiers.A128KW);
			jwe.setEncryptionMethodHeaderParameter(ContentEncryptionAlgorithmIdentifiers.AES_128_CBC_HMAC_SHA_256);
			jwe.setKey(key);
			String serializedJwe = jwe.getCompactSerialization();

			return serializedJwe;
		} catch (Exception e) {
			throw new BOException("Failed to generate access token for: " + login.getUserName());
		}
	}
}