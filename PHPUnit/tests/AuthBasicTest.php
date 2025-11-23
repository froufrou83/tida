<?php
require('app/AuthBasic.php');

use PHPUnit\Framework\TestCase;

class AuthBasicTest extends TestCase
{

    private $instance;

    public function setUp(): void
    {
        $this->instance = new AuthBasic();
    }

    public function tearDown(): void
    {
        unset($this->instance);
    }

    public function testCreateCode()
    {
        $out = $this->instance->createCode();
        fwrite(STDERR, print_r($out, true));
        $len = strlen($out);
        $this->assertIsNumeric($out, 'Wylosowano: ' . $out);
        $this->assertEquals(6, $len, 'Długość: ' . $len);

        $out = $this->instance->createCode(4);
        $len = strlen($out);
        $this->assertIsNumeric($out, 'Wylosowano: ' . $out);
        $this->assertEquals(4, $len, 'Długość: ' . $len);

        $out = str_pad(1111, 6, '0', STR_PAD_LEFT);
        $len = strlen($out);
        $this->assertIsNumeric($out, 'Wylosowano: ' . $out);
        $this->assertEquals(6, $len, 'Długość: ' . $len);
    }

    public function testCreateAuthToken()
    {
        $exp = array(
            'emlAuth' => 'gpetri@gplweb.pl',
            'authCode' => '131313',
            'authDate' => date("Y-m-d"),
            'authHour' => date("H:i:s"),
            'addrIp' => '127.0.0.1',
            'reqOs' => 'Linux',
            'reqBrw' => 'FF'
        );

        $out = $this->instance->createAuthToken('gpetri@gplweb.pl', 13);
        $out['authCode'] = '131313';

        $this->assertEquals($exp, $out, 'Tablice są różne');
    }

    public function testGenFingerprint()
    {
        $fingerprint = $this->instance->genFingerprint('sha512');

        $this->assertIsString($fingerprint, 'Fingerprint powinien być stringiem');
        $this->assertEquals(128, strlen($fingerprint), 'Długość SHA512 powinna wynosić 128 znaków');

        $fingerprint2 = $this->instance->genFingerprint('sha256');
        $this->assertEquals(64, strlen($fingerprint2), 'Długość SHA256 powinna wynosić 64 znaki');
    }

    public function testVerifyQuickRegCode()
    {
        $this->instance->createAuthToken('test@example.com', 1);

        $file = dirname(__FILE__) . '/../app/db.txt';
        $fData = file_get_contents($file);
        $data = unserialize($fData);
        $validCode = $data['authCode'];

        $result = $this->instance->verifyQuickRegCode($validCode);
        $this->assertTrue($result, 'Kod powinien być poprawny');

        $result = $this->instance->verifyQuickRegCode('000000');
        $this->assertFalse($result, 'Niepoprawny kod powinien zwrócić false');

        $result = $this->instance->verifyQuickRegCode('12345');
        $this->assertFalse($result, 'Kod o niepoprawnej długości powinien zwrócić false');

        $result = $this->instance->verifyQuickRegCode('abcdef');
        $this->assertFalse($result, 'Kod niebędący liczbą powinien zwrócić false');
    }

    public function testCompAuthCode()
    {
        $email = 'test@example.com';
        $id = 1;

        $token = $this->instance->createAuthToken($email, $id);
        $authCode = $token['authCode'];

        $result = $this->instance->compAuthCode($email, $id, $authCode);
        $this->assertTrue($result, 'Kod powinien być poprawny');

        $result = $this->instance->compAuthCode($email, $id, '000000');
        $this->assertFalse($result, 'Niepoprawny kod powinien zwrócić false');
    }
}
