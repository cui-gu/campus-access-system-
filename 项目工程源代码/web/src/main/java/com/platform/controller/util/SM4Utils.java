package com.platform.controller.util;

import org.bouncycastle.crypto.engines.SM4Engine;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.util.encoders.Base64;

public class SM4Utils {
    // SM4加密所需的密钥和IV（应从配置文件或环境变量获取）
    private static final String SM4_KEY = "0123456789abcdef"; // 16字节密钥
    private static final String SM4_IV = "abcdef9876543210";  // 16字节初始向量

    // 字符编码
    private static final String CHARSET = "UTF-8";

    /**
     * SM4加密方法
     * @param plainText 明文
     * @param key 密钥
     * @param iv 初始向量
     * @return 加密后的Base64编码字符串
     * @throws Exception
     */
    public static String encrypt(String plainText, String key, String iv) throws Exception {
        if (plainText == null || plainText.isEmpty()) {
            return null;
        }

        // 转换密钥和IV
        byte[] keyBytes = key.getBytes(CHARSET);
        byte[] ivBytes = iv.getBytes(CHARSET);

        // 创建加密器
        PaddedBufferedBlockCipher cipher = new PaddedBufferedBlockCipher(new SM4Engine());
        ParametersWithIV parameters = new ParametersWithIV(new KeyParameter(keyBytes), ivBytes);
        cipher.init(true, parameters);

        // 执行加密
        byte[] input = plainText.getBytes(CHARSET);
        byte[] output = new byte[cipher.getOutputSize(input.length)];
        int length = cipher.processBytes(input, 0, input.length, output, 0);
        length += cipher.doFinal(output, length);

        // 返回Base64编码的密文
        return Base64.toBase64String(output, 0, length);
    }

    /**
     * SM4解密方法
     * @param cipherText 加密后的Base64编码字符串
     * @param key 密钥
     * @param iv 初始向量
     * @return 解密后的明文
     * @throws Exception
     */
    public static String decrypt(String cipherText, String key, String iv) throws Exception {
        if (cipherText == null || cipherText.isEmpty()) {
            return null;
        }

        try {
            // 转换密钥和IV
            byte[] keyBytes = key.getBytes(CHARSET);
            byte[] ivBytes = iv.getBytes(CHARSET);

            // 解码Base64密文
            byte[] cipherBytes = Base64.decode(cipherText);

            // 创建解密器
            PaddedBufferedBlockCipher cipher = new PaddedBufferedBlockCipher(new SM4Engine());
            ParametersWithIV parameters = new ParametersWithIV(new KeyParameter(keyBytes), ivBytes);
            cipher.init(false, parameters);

            // 执行解密
            byte[] output = new byte[cipher.getOutputSize(cipherBytes.length)];
            int length = cipher.processBytes(cipherBytes, 0, cipherBytes.length, output, 0);
            length += cipher.doFinal(output, length);

            // 返回明文字符串
            return new String(output, 0, length, CHARSET);
        } catch (Exception e) {
            System.err.println("解密失败，密文可能已损坏: " + cipherText);
            e.printStackTrace();
            throw new Exception("解密失败", e);
        }
    }
}