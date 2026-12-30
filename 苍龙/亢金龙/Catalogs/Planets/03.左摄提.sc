// Object * pi.01 Boo  ---  Star  ---  OID=@2287108   (@@47985,5)  ---  coobox=14162 
// Object types: Double or Multiple Star,Star,Infra-Red Source 
// NoirLab: https://www.ctio.noirlab.edu/~atokovin/stars/stars.php?cat=HIP&number=71762
Remove "PI1 Boo" {ParentBody "PI Boo"}
Remove "PI2 Boo" {ParentBody "PI Boo"}
Barycenter "PI1 Boo/HIP 71762/Gaia DR3 1234645287617291520/PLX 3316/AG+16 1437/BD+17 2768/GC 19769/GCRV 8533/HD 129174/HIC 71762/HR 5475/PPM 130766/ROT 2100/SAO 101138/SKY# 26678/UBV 12795/ALS 17416/PI Boo/CSI+17 2768 4/IRAS 14383+1637/JP11 2526/UBV 12796/UBV M 20301/uvby98 100129174/** STF 1864A/IDS 14360+1651 A/TYC 1477-1336-1/UCAC4 533-056212/29 Boo A/ADS 9338 A/BD+17 2768A/CCDM J14407+1625A/CSI+17 2768 1/GEN# +1.00129174A/uvby98 100129174 A/WDS J14407+1625A/Renson 36820/WEB 12364/Gaia DR2 1234645287617291520"
{
	ParentBody      "ADS 9338"
	BinaryOrbit     
	{
		Epoch           2455197
		Separation      538.6
		PositionAngle   110.5
	}
}

Star "PI1 Boo A"
{
	DateUpdated     "2026-12-30"
	ParentBody      "PI1 Boo"
	Class           "B9IIIpHgMnSi"
	AbsMagn         -0.39
	MassSol         3.49
	RadSol          3.2
	LumBol          214
	Teff            12052
	FeH             0.18

	BinaryOrbit // 系统生成
	{
		RefPlane        "Equator"
		SemiMajorAxis   0.259630829
		Eccentricity    0.645157374
		Inclination     1.13508117
		AscendingNode   0
		ArgOfPericenter 118.758645
		MeanAnomaly     -163.423683
	}
}

Star "PI1 Boo B"
{
	ParentBody      "PI1 Boo"
	Class           "F5.4?"
}

// Object * pi.02 Boo  ---  Star  ---  OID=@2287109   (@@47985,6)  ---  coobox=14162 
// Object types: Double or Multiple Star,Variable Star,Star 
Star "PI2 Boo/Gaia DR3 1234645287617291392/29 Boo B/ADS 9338 B/BD+17 2768B/CCDM J14407+1625B/CSI+17 2768 2/CSV 101461/GC 19770/GCRV 8534/GEN# +1.00129175/HD 129175/HR 5476/NSV 6763/ROT 2101/SAO 101139/SKY# 26679/SV* ZI 1080/WDS J14407+1625B/Renson 36830/TYC 1477-1337-1/UCAC4 533-056213/WEB 12365/Gaia DR2 1234645287617291392"
{
	DateUpdated     "2026-12-30"
	ParentBody      "ADS 9338"
	Parallax        10.5019
	AppMagn         5.761
	Class           "A6V"
	AbsMagn         0.87 // 计算的值
	MassSol         2.46
	RadSol          4.116550528926774 // log(g) = 3.60 cm/s^2
	LumBol          48.404076539166475  // 计算的值
	Teff            7504
	FeH             0.580
}

// Object * zet Boo  ---  Double or Multiple Star  ---  OID=@2287397   (@@47998,4)  ---  coobox=14170 
// Object types: Near-IR Source (λ < 3 µm),Double or Multiple Star,Variable Star,Star,Infra-Red Source,UV-emission Source 
Remove "ZET Boo A" {ParentBody "ZET Boo"}
Remove "ZET Boo B" {ParentBody "ZET Boo"}
Barycenter "左摄提三/ZET Boo/TIC 416608593/GEN# +1.00129247/Gaia DR3 1185648953539868800/HIP 71795/PLX 3320/WDS J14411+1344AB/30 Boo/ADS 9343 AB/AG+13 1410/BD+14 2770/CCDM J14411+1344AB/CSI+14 2770 1/GAT 1021/GC 19777/GCRV 8537/GSC 00917-01471/HIC 71795/IDS 14364+1409 AB/N30 3317/NSV 6766/PPM 400195/SAO 101145/TD1 17636/UBV 12802/YZ 13 5180/2MASS J14410892+1343419/** STF 1865AB/AKARI-IRC-V1 J1441089+134341/IRAS 14387+1356"
{
	DateUpdated     "2026-12-30"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              14 41 8.95158
	Dec             13 43 41.8967
	Parallax        18.56
	AppMagn         3.78
	ParentBody      "ADS 9343"
	
	BinaryOrbit     
	{
		Period          3E6
		Separation      41300
	}
}

// Object * zet Boo A  ---  High Proper Motion Star  ---  OID=@2287399   (@@47998,6)  ---  coobox=14170 
// Object types: High Proper Motion Star,Double or Multiple Star,Star 
Star "ZET Boo A/WDS J14411+1344A/30 Boo A/ADS 9343 A/CCDM J14411+1344A/CSI+14 2770 3/HD 129247/HR 5478/IDS 14364+1409 A/ROT 2102/** STF 1865A/TYC 917-1471-2"
{
	DateUpdated     "2026-12-30"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              14 41 8.960182
	Dec             13 43 41.81182
	ParentBody      "HIP 71795"
	Class           "A1V"
	AbsMagn         0.13
	MassSol         2.21
	RadSol          2.6
	LumBol          36.5191887105755
	Teff            8800
	Age             0.56

	BinaryOrbit     
	{
		Period          125.04
		Separation      41.84
		Eccentricity    0.980450
		Inclination     125.88
		AscendingNode   176.63
		Epoch           2460293.837221459
		ArgOfPericenter 242.08
		MeanAnomaly     0
	}
}

Star "ZET Boo B/30 Boo B/ADS 9343 B/CCDM J14411+1344B/CSI+14 2770 4/GCRV 64948/HD 129246/HGAM 629/HR 5477/IDS 14364+1409 B/SKY# 26692/WDS J14411+1344B/** STF 1865B/TYC 917-1471-1/WEB 12368"
{
	DateUpdated     "2026-12-30"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              14 41 8.907838
	Dec             13 43 42.3007
	ParentBody      "HIP 71795"
	Class           "A2V"
	MassSol         2.15
	RadSol          2.4
	LumBol          30.415743137762703
	Teff            8750
	Age             0.56
}

// Object HD 129153  ---  High Proper Motion Star  ---  OID=@2287396   (@@47998,3)  ---  coobox=14170 
// Object types: High Proper Motion Star,Near-IR Source (λ < 3 µm),Star,Infra-Red Source,UV-emission Source 
// 丹霞：左摄提三形成离心率这么大的轨道很可能就是这个恒星在外面拉
Star "TIC 119613557/HIP 71759/Gaia DR3 1179640088134099456/AG+13 1409/BD+14 2769/GAT 1020/GC 19766/GCRV 8531/GEN# +1.00129153/GSC 00917-01472/HD 129153/HIC 71759/HR 5473/IRAS 14383+1344/PPM 130765/SAO 101137/SKY# 26677/TD1 17632/TYC 917-1472-1/UBV M 20299/YPAC 540/YZ 13 5177/uvby98 100129153/2MASS J14404238+1332035/WEB 12363/Gaia DR2 1179640088134099456"
{
	DateUpdated     "2026-12-30"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              14 40 42.392880156
	Dec             13 32 3.562108152
	Parallax        19.3257
	AppMagn         5.925
	ParentBody      "ADS 9343"
	Class           "F0V"
	AbsMagn         2.37
	MassSol         1.79
	RadSol          1.70
	LumBol          9.01
	Teff            7660
}