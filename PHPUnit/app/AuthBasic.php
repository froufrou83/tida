<?php

class AuthBasic
{

    public function genFingerprint($algo = 'sha512')
    {
        $userAgent = $_SERVER['HTTP_USER_AGENT'] ?? 'unknown';
        $ipAddress = $_SERVER['REMOTE_ADDR'] ?? '127.0.0.1';
        $data = $userAgent . $ipAddress . time();
        return hash_hmac($algo, $data, 'secret_key', false);
    }

    public function createCode($length = 6, $min = 1, $max = 999999)
    {
        $code = rand($min, $max);
        return str_pad($code, $length, '0', STR_PAD_LEFT);
    }

    public function createAuthToken($email, $id)
    {
        $authCode = $this->createCode();
        $authDate = date("Y-m-d");
        $authHours = date("H:i:s");
        $addrIp = '127.0.0.1';
        $opSys = 'Linux';
        $browser = 'FF';

        $cont = array(
            'emlAuth' => $email,
            'authCode' => $authCode,
            'authDate' => $authDate,
            'authHour' => $authHours,
            'addrIp' => $addrIp,
            'reqOs' => $opSys,
            'reqBrw' => $browser
        );

        $tbl = 'cmsWebsiteAuth';
        $cols = 'session_id, usrId, addrIp, fingerprint, dateTime, content, email, authCode';
        $vals = '1234567890,$id,$addrIp,hash_hmac(sha512+USER_AGENT+hash()+TRUE),$dt,0,$eml,$code';

        $file = dirname(__FILE__) . '/db.txt';
        file_put_contents($file, serialize($cont));
        $fData = file_get_contents($file);

        $tok = (unserialize($fData) == $cont) ? 0 : 'err:1045';
        $resp = ($tok === 0) ? $cont : false;
        return $resp;
    }

    public function compAuthCode($emlAuth, $idzAuth, $authCode)
    {
        $file = dirname(__FILE__) . '/db.txt';
        if (!file_exists($file)) {
            return false;
        }

        $fData = file_get_contents($file);
        $data = unserialize($fData);

        if ($data && $data['emlAuth'] === $emlAuth && $data['authCode'] === $authCode) {
            return true;
        }

        return false;
    }

    public function doAuthByEmail($person, $email)
    {
        return true;
    }

    public function checkIfValidReqest($person, $email)
    {
        return $this->checkIfValidReqest2f($email, 0);
    }

    private function checkIfValidReqest2f($emlAuth, $idzAuth)
    {
        $file = dirname(__FILE__) . '/db.txt';
        if (!file_exists($file)) {
            return false;
        }

        $fData = file_get_contents($file);
        $data = unserialize($fData);

        if ($data && $data['emlAuth'] === $emlAuth) {
            return true;
        }

        return false;
    }

    public function verifyQuickRegCode($codeNo)
    {
        if (strlen($codeNo) !== 6) {
            return false;
        }

        if (!is_numeric($codeNo)) {
            return false;
        }

        $file = dirname(__FILE__) . '/db.txt';
        if (!file_exists($file)) {
            return false;
        }

        $fData = file_get_contents($file);
        $data = unserialize($fData);

        if ($data && isset($data['authCode']) && $data['authCode'] === $codeNo) {
            return true;
        }

        return false;
    }
}
