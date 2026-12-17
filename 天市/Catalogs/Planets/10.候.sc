// Object * alf Oph  ---  Double or Multiple Star  ---  OID=@2715185   (@@53645,0)  ---  coobox=18122 
// Object types: High Proper Motion Star,Mid-IR Source (3 to 30 µm),Near-IR Source (λ < 3 µm),Variable Star,High Proper Motion Star,Double or Multiple Star,Star,Infra-Red Source,UV-emission Source,X-ray Source 
Remove "Rasalhague A" {ParentBody "Rasalhague"}
Remove "Rasalhague B" {ParentBody "Rasalhague"}
Star "ALF Oph A"
{
	DateUpdated     "2026-12-17"
	ParentBody      "GJ 681"
	Class           "A5IVnn"
	AbsMagn         1.248
	MassSol         2.20
	DimensionsSol   (5.716, 4.776, 5.716)
	LumBol          31.30
	Teff            7569
	Temperature     (7569, 9384, 7569)
	RotationPeriod  14.33
	Obilquity       69
	Age             0.77

	BinaryOrbit     
	{
		PeriodDays      3139.72
		Separation      6.104573216146768 // 409.8 mas
		Eccentricity    0.93912
		Inclination     130.679
		AscendingNode   236.86
		Epoch           2456028.2
		ArgOfPericenter 350.21
		MeanAnomaly     0
	}
}

Star "ALF Oph B"
{
	DateUpdated     "2026-12-17"
	ParentBody      "GJ 681"
	Class           "K5-7V"
	MassSol         0.824
	RadSol          0.74
	LumBol          0.25
	Teff            4750
}