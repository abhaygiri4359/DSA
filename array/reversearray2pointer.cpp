#include<iostream>
using namespace std;
int main()
{
	int arr[5]={1,2,3,4,5};
	int n=sizeof(arr)/sizeof(arr[0]);
	int temp;
	int i;
	int j=n-1;
	for(i=0;i<=n/2;i++)
	{
		swap(arr[i],arr[j]);
		
		j--;
	}
	for(i=0;i<n;i++)
	cout<<arr[i];

}