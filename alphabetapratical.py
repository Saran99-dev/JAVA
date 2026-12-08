
def alphabeta(depth,node,is_max,value,alpha,beta):
    if(depth==3):
        return value[node]
    if(is_max):
        best=float('-inf')
        for i in range(2):
            values=alphabeta(depth+1,node*2+i,False,value,alpha,beta)
            best=max(best,values)
            alpha=max(alpha,best)
            if(alpha>=beta):
                return
        return best
    else:
        best=float('inf')
        for i in range(2):
            values=alphabeta(depth+1,node*2+i,True,value,alpha,beta)
            best=max(best,values)
            alpha=max(alpha,best)
            if(alpha>=beta):
                return
        return best
value=[4,6,5,2]
print("ALPHA BETA PRUNING")
result=alphabeta(0,0,True,value,float('-inf'),float('inf'))
print("Optimal Value: ",result)

  
