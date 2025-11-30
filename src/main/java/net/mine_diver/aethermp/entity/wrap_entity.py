import os

def process(f, o):
	s = ""
	found = False
	for l in o.read().splitlines():
		s += l + "\n"
		if "extends Entity" in l:
			print("found "+f)
			found = True;
			name = f.replace(".java", "")
			s += "	@com.kcx.eagler.Reflectable\n"
			s += "	public static "+name+" init(World world) {return new "+name+"(world);}\n"
		
	o.close()
	if found:
		o = open(f, "w")
		o.write(s)
		o.close()
		print("wrote")

for f in os.listdir("."):
	if f.endswith(".java"):
		o = open(f)
		process(f, o)