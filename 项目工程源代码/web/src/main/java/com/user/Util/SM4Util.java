package com.user.Util;

import org.bouncycastle.crypto.engines.SM4Engine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.util.encoders.Hex;

import java.nio.charset.StandardCharsets;
import java.security.Security;

public class SM4Util {
    // 确保密钥长度为16字节（128位）
    private static final byte[] keyBytes = "0123456789abcdef".getBytes(StandardCharsets.UTF_8);
    private static final byte[] ivBytes = "abcdef9876543210".getBytes(StandardCharsets.UTF_8);

    static {
        // 注册BouncyCastle提供者
        Security.addProvider(new BouncyCastleProvider());
    }

    public static String encrypt(String plainText) {
        try {
            // 创建SM4加密引擎
            SM4Engine engine = new SM4Engine();
            CBCBlockCipher blockCipher = new CBCBlockCipher(engine);
            PaddedBufferedBlockCipher cipher = new PaddedBufferedBlockCipher(blockCipher);

            // 初始化加密参数
            KeyParameter keyParam = new KeyParameter(keyBytes);
            ParametersWithIV paramWithIV = new ParametersWithIV(keyParam, ivBytes);
            cipher.init(true, paramWithIV);

            // 执行加密
            byte[] input = plainText.getBytes(StandardCharsets.UTF_8);
            byte[] output = new byte[cipher.getOutputSize(input.length)];
            int length = cipher.processBytes(input, 0, input.length, output, 0);
            length += cipher.doFinal(output, length);

            // 返回加密结果
            return new String(Hex.encode(output));
        } catch (Exception e) {
            throw new RuntimeException("SM4加密失败", e);
        }
    }

    public static String decrypt(String cipherText) {
        try {
            // 创建SM4解密引擎
            SM4Engine engine = new SM4Engine();
            CBCBlockCipher blockCipher = new CBCBlockCipher(engine);
            PaddedBufferedBlockCipher cipher = new PaddedBufferedBlockCipher(blockCipher);

            // 初始化解密参数
            KeyParameter keyParam = new KeyParameter(keyBytes);
            ParametersWithIV paramWithIV = new ParametersWithIV(keyParam, ivBytes);
            cipher.init(false, paramWithIV);

            // 执行解密
            byte[] input = Hex.decode(cipherText);
            byte[] output = new byte[cipher.getOutputSize(input.length)];
            int length = cipher.processBytes(input, 0, input.length, output, 0);
            length += cipher.doFinal(output, length);

            // 返回解密结果
            return new String(output, 0, length, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("SM4解密失败", e);
        }
    }
}